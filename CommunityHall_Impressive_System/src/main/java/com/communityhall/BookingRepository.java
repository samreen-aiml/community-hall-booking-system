package com.communityhall;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;
public interface BookingRepository extends JpaRepository<Booking,Long>{
 boolean existsByHallNameAndEventDateAndStatusNot(String hallName,LocalDate eventDate,String status);
 List<Booking> findAllByOrderByCreatedAtDesc();
}