package com.example.busbooking.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name="bus_bookings", indexes={@Index(name="idx_group", columnList="booking_id")})
public class BusBooking {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long recordId;
    @Column(name="booking_id", nullable=false)
    private Integer bookingId;
    @Column(nullable=false, unique=true, length=12)
    private String pnr;
    @Column(nullable=false, length=100)
    private String passengerName;
    @Column(nullable=false)
    private Integer passengerAge;
    @Column(nullable=false, length=20)
    private String busNumber;
    @Column(nullable=false, length=50)
    private String source;
    @Column(nullable=false, length=50)
    private String destination;
    @Column(nullable=false)
    private LocalDate travelDate;
    @Column(nullable=false)
    private Integer seatNumber;
    @Column(nullable=false, length=1)
    private String berthType;
    @Column(nullable=false)
    private Double ticketFare;
    @Column(length=120)
    private String userEmail;
    public Long getRecordId(){return recordId;} public void setRecordId(Long v){recordId=v;}
    public Integer getBookingId(){return bookingId;} public void setBookingId(Integer v){bookingId=v;}
    public String getPnr(){return pnr;} public void setPnr(String v){pnr=v;}
    public String getPassengerName(){return passengerName;} public void setPassengerName(String v){passengerName=v;}
    public Integer getPassengerAge(){return passengerAge;} public void setPassengerAge(Integer v){passengerAge=v;}
    public String getBusNumber(){return busNumber;} public void setBusNumber(String v){busNumber=v;}
    public String getSource(){return source;} public void setSource(String v){source=v;}
    public String getDestination(){return destination;} public void setDestination(String v){destination=v;}
    public LocalDate getTravelDate(){return travelDate;} public void setTravelDate(LocalDate v){travelDate=v;}
    public Integer getSeatNumber(){return seatNumber;} public void setSeatNumber(Integer v){seatNumber=v;}
    public String getBerthType(){return berthType;} public void setBerthType(String v){berthType=v;}
    public Double getTicketFare(){return ticketFare;} public void setTicketFare(Double v){ticketFare=v;}
    public String getUserEmail(){return userEmail;} public void setUserEmail(String v){userEmail=v;}
}
