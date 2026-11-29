package com.example.busbooking.repository;
import com.example.busbooking.entity.BusBooking; import org.springframework.data.jpa.repository.JpaRepository; import java.time.LocalDate; import java.util.List; import java.util.Optional;
public interface BusBookingRepository extends JpaRepository<BusBooking,Long> {
 List<BusBooking> findBySourceIgnoreCaseAndDestinationIgnoreCase(String source,String destination);
 List<BusBooking> findByTravelDate(LocalDate travelDate);
 List<BusBooking> findByPassengerNameContainingIgnoreCase(String passengerName);
 List<BusBooking> findByBookingId(Integer bookingId);
 Optional<BusBooking> findByPnrIgnoreCase(String pnr);
 List<BusBooking> findByUserEmailIgnoreCase(String email);
 boolean existsByBusNumberIgnoreCaseAndTravelDateAndSeatNumberAndBerthType(String busNumber,LocalDate travelDate,Integer seatNumber,String berthType);
 boolean existsByBusNumberIgnoreCaseAndTravelDateAndSeatNumberAndBerthTypeAndRecordIdNot(String busNumber,LocalDate travelDate,Integer seatNumber,String berthType,Long recordId);
}
