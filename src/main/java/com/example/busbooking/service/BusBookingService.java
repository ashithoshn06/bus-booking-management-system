package com.example.busbooking.service;

import com.example.busbooking.dto.BusBookingDTO;
import com.example.busbooking.entity.BusBooking;
import com.example.busbooking.repository.BusBookingRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
@Transactional
public class BusBookingService {
    private final BusBookingRepository repo;
    private static final String PNR_ALPHABET = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789";

    public BusBookingService(BusBookingRepository repo) { this.repo = repo; }

    public synchronized List<BusBookingDTO> createGroup(List<BusBookingDTO> dtos, String email) {
        if (dtos == null || dtos.isEmpty() || dtos.size() > 6)
            throw new IllegalArgumentException("A booking must contain between 1 and 6 passengers.");
        Integer groupId = lowestAvailableGroupId();
        Set<String> requested = new HashSet<>();
        for (BusBookingDTO d : dtos) {
            String key = d.getBusNumber() + "|" + d.getTravelDate() + "|" + d.getBerthType() + "|" + d.getSeatNumber();
            if (!requested.add(key)) throw new DuplicateSeatException("Duplicate berth selected in this booking: " + d.getBerthType() + d.getSeatNumber());
            validateAvailable(d, null);
        }
        List<BusBooking> saved = new ArrayList<>();
        for (BusBookingDTO d : dtos) {
            BusBooking b = from(d);
            b.setBookingId(groupId);
            b.setPnr(generatePnr());
            b.setUserEmail(email);
            saved.add(repo.save(b));
        }
        return saved.stream().map(this::toDTO).toList();
    }

    public BusBookingDTO create(BusBookingDTO d) { return createGroup(List.of(d), d.getUserEmail()).get(0); }

    private Integer lowestAvailableGroupId() {
        Set<Integer> used = repo.findAll().stream().map(BusBooking::getBookingId).collect(Collectors.toSet());
        int n = 1;
        while (used.contains(n)) n++;
        return n;
    }

    private String generatePnr() {
        String pnr;
        do {
            StringBuilder b = new StringBuilder(6);
            for (int i = 0; i < 6; i++) b.append(PNR_ALPHABET.charAt(new Random().nextInt(PNR_ALPHABET.length())));
            pnr = b.toString();
        } while (repo.findByPnrIgnoreCase(pnr).isPresent());
        return pnr;
    }

    private void validateAvailable(BusBookingDTO d, Long ignoreRecordId) {
        boolean taken = ignoreRecordId == null
                ? repo.existsByBusNumberIgnoreCaseAndTravelDateAndSeatNumberAndBerthType(d.getBusNumber(), d.getTravelDate(), d.getSeatNumber(), d.getBerthType())
                : repo.existsByBusNumberIgnoreCaseAndTravelDateAndSeatNumberAndBerthTypeAndRecordIdNot(d.getBusNumber(), d.getTravelDate(), d.getSeatNumber(), d.getBerthType(), ignoreRecordId);
        if (taken) throw new DuplicateSeatException("Berth " + d.getBerthType() + String.format("%02d", d.getSeatNumber()) + " is already booked for this coach and date.");
    }

    @Transactional(readOnly = true)
    public List<BusBookingDTO> all() { return repo.findAll().stream().map(this::toDTO).toList(); }
    @Transactional(readOnly = true)
    public List<String> availability(String bus, LocalDate date) { return repo.findAll().stream().filter(b -> b.getBusNumber().equalsIgnoreCase(bus) && b.getTravelDate().equals(date)).map(b -> b.getBerthType() + String.format("%02d", b.getSeatNumber())).toList(); }
    @Transactional(readOnly = true)
    public BusBookingDTO byRecordId(Long id) { return toDTO(repo.findById(id).orElseThrow(() -> new BookingNotFoundException("Ticket record not found: " + id))); }
    @Transactional(readOnly = true)
    public BusBookingDTO byRecordIdForUser(Long id, String email) { BusBooking b = repo.findById(id).orElseThrow(() -> new BookingNotFoundException("Ticket not found for your account")); if (b.getUserEmail() == null || !b.getUserEmail().equalsIgnoreCase(email)) throw new BookingNotFoundException("Ticket not found for your account"); return toDTO(b); }
    @Transactional(readOnly = true)
    public List<BusBookingDTO> byGroupId(Integer id) { return repo.findByBookingId(id).stream().map(this::toDTO).toList(); }
    @Transactional(readOnly = true)
    public List<BusBookingDTO> byGroupForUser(Integer id, String email) {
        List<BusBooking> list = repo.findByBookingId(id);
        if (list.isEmpty() || list.stream().anyMatch(b -> b.getUserEmail() == null || !b.getUserEmail().equalsIgnoreCase(email)))
            throw new BookingNotFoundException("Booking ID not found for your account");
        return list.stream().map(this::toDTO).toList();
    }
    @Transactional(readOnly = true)
    public BusBookingDTO byPnr(String pnr) { return toDTO(repo.findByPnrIgnoreCase(pnr).orElseThrow(() -> new BookingNotFoundException("PNR not found: " + pnr))); }
    @Transactional(readOnly = true)
    public BusBookingDTO byPnrForUser(String pnr, String email) {
        BusBooking b = repo.findByPnrIgnoreCase(pnr).orElseThrow(() -> new BookingNotFoundException("PNR not found for your account"));
        if (b.getUserEmail() == null || !b.getUserEmail().equalsIgnoreCase(email)) throw new BookingNotFoundException("PNR not found for your account");
        return toDTO(b);
    }
    @Transactional(readOnly = true)
    public List<BusBookingDTO> byUser(String email) { return repo.findByUserEmailIgnoreCase(email).stream().map(this::toDTO).toList(); }

    public BusBookingDTO update(Long recordId, BusBookingDTO d) {
        BusBooking b = repo.findById(recordId).orElseThrow(() -> new BookingNotFoundException("Ticket record not found"));
        validateAvailable(d, recordId);
        b.setPassengerName(d.getPassengerName()); b.setPassengerAge(d.getPassengerAge()); b.setBusNumber(d.getBusNumber());
        b.setSource(d.getSource()); b.setDestination(d.getDestination()); b.setTravelDate(d.getTravelDate());
        b.setSeatNumber(d.getSeatNumber()); b.setBerthType(d.getBerthType()); b.setTicketFare(d.getTicketFare());
        return toDTO(repo.save(b));
    }
    public void deleteRecord(Long id) { repo.delete(repo.findById(id).orElseThrow(() -> new BookingNotFoundException("Ticket record not found"))); }
    public void deletePnrForUser(String pnr, String email) {
        BusBooking b = repo.findByPnrIgnoreCase(pnr).orElseThrow(() -> new BookingNotFoundException("PNR not found"));
        if (b.getUserEmail() == null || !b.getUserEmail().equalsIgnoreCase(email)) throw new BookingNotFoundException("PNR not found for your account");
        repo.delete(b);
    }
    public void deletePnrAdmin(String pnr) { repo.delete(repo.findByPnrIgnoreCase(pnr).orElseThrow(() -> new BookingNotFoundException("PNR not found"))); }
    public void deleteGroup(Integer id) { List<BusBooking> list = repo.findByBookingId(id); if (list.isEmpty()) throw new BookingNotFoundException("Booking ID not found"); repo.deleteAll(list); }
    @Transactional(readOnly = true)
    public List<BusBookingDTO> byRoute(String s, String d) { return repo.findBySourceIgnoreCaseAndDestinationIgnoreCase(s, d).stream().map(this::toDTO).toList(); }
    @Transactional(readOnly = true)
    public List<BusBookingDTO> byDate(LocalDate d) { return repo.findByTravelDate(d).stream().map(this::toDTO).toList(); }
    @Transactional(readOnly = true)
    public List<BusBookingDTO> byPassenger(String p) { return repo.findByPassengerNameContainingIgnoreCase(p).stream().map(this::toDTO).toList(); }

    private BusBooking from(BusBookingDTO d) {
        BusBooking b = new BusBooking(); b.setPassengerName(d.getPassengerName()); b.setPassengerAge(d.getPassengerAge());
        b.setBusNumber(d.getBusNumber()); b.setSource(d.getSource()); b.setDestination(d.getDestination()); b.setTravelDate(d.getTravelDate());
        b.setSeatNumber(d.getSeatNumber()); b.setBerthType(d.getBerthType()); b.setTicketFare(d.getTicketFare()); return b;
    }
    private BusBookingDTO toDTO(BusBooking b) {
        BusBookingDTO d = new BusBookingDTO(); d.setRecordId(b.getRecordId()); d.setBookingId(b.getBookingId()); d.setPnr(b.getPnr());
        d.setPassengerName(b.getPassengerName()); d.setPassengerAge(b.getPassengerAge()); d.setBusNumber(b.getBusNumber());
        d.setSource(b.getSource()); d.setDestination(b.getDestination()); d.setTravelDate(b.getTravelDate()); d.setSeatNumber(b.getSeatNumber());
        d.setBerthType(b.getBerthType()); d.setTicketFare(b.getTicketFare()); d.setUserEmail(b.getUserEmail()); return d;
    }
}
