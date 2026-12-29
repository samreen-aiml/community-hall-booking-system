package com.communityhall;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;
@Entity @Table(name="bookings")
public class Booking {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private String bookingCode, customerName, phone, email, hallName, eventType, eventTime, status;
 private LocalDate eventDate;
 private int guests;
 private double amount;
 private LocalDateTime createdAt;
 @PrePersist public void init(){if(bookingCode==null)bookingCode="CH-"+UUID.randomUUID().toString().substring(0,8).toUpperCase();if(status==null)status="CONFIRMED";if(createdAt==null)createdAt=LocalDateTime.now();}
 public Long getId(){return id;} public String getBookingCode(){return bookingCode;} public void setBookingCode(String x){bookingCode=x;}
 public String getCustomerName(){return customerName;} public void setCustomerName(String x){customerName=x;}
 public String getPhone(){return phone;} public void setPhone(String x){phone=x;}
 public String getEmail(){return email;} public void setEmail(String x){email=x;}
 public String getHallName(){return hallName;} public void setHallName(String x){hallName=x;}
 public String getEventType(){return eventType;} public void setEventType(String x){eventType=x;}
 public String getEventTime(){return eventTime;} public void setEventTime(String x){eventTime=x;}
 public LocalDate getEventDate(){return eventDate;} public void setEventDate(LocalDate x){eventDate=x;}
 public int getGuests(){return guests;} public void setGuests(int x){guests=x;}
 public double getAmount(){return amount;} public void setAmount(double x){amount=x;}
 public String getStatus(){return status;} public void setStatus(String x){status=x;}
 public LocalDateTime getCreatedAt(){return createdAt;}
}