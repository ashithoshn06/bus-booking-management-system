package com.example.busbooking.dto;
import jakarta.validation.constraints.*; import java.time.LocalDate;
public class BusBookingDTO {
 private Long recordId; private Integer bookingId; private String pnr;
 @NotBlank @Size(max=100) private String passengerName;
 @NotNull @Min(0) @Max(120) private Integer passengerAge;
 @NotBlank @Size(max=20) private String busNumber;
 @NotBlank @Size(max=50) private String source; @NotBlank @Size(max=50) private String destination;
 @NotNull @FutureOrPresent private LocalDate travelDate;
 @NotNull @Min(1) @Max(15) private Integer seatNumber;
 @NotBlank @Pattern(regexp="[LU]") private String berthType;
 @NotNull @DecimalMin("0.00") private Double ticketFare; private String userEmail;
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
