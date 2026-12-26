package com.psb.meeting_scheduler.repository;

import com.psb.meeting_scheduler.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Repository
public interface BookingRepository
        extends JpaRepository<Booking, Long> {

    List<Booking> findByRoomId(Long roomId);

    List<Booking> findByRoomIdAndBookingDate(
            Long roomId,
            LocalDate bookingDate);
    
    List<Booking> findByRoomIdAndBookingDateAndStatus(
            Long roomId,
            LocalDate bookingDate, String status);

    List<Booking> findByBookingDate(LocalDate bookingDate);

    List<Booking> findByLdapUserId(String ldapUserId);

    /**
     * Used while creating booking.
     * Checks overlapping bookings.
     */
    @Query("""
    	       SELECT b
    	       FROM Booking b
    	       WHERE b.room.id = :roomId
    	         AND b.bookingDate = :bookingDate
    	         AND b.status = 'ACTIVE'
    	         AND b.startTime < :endTime
    	         AND b.endTime > :startTime
    	       """)
    	List<Booking> findConflictingBookings(
    	        Long roomId,
    	        LocalDate bookingDate,
    	        LocalTime startTime,
    	        LocalTime endTime);


    @Query("""
            SELECT b
            FROM Booking b
            WHERE b.room.office.id = :officeId
              AND b.bookingDate = :bookingDate
            ORDER BY b.room.roomName,
                     b.startTime
            """)
    List<Booking> findOfficeBookings(
            Long officeId,
            LocalDate bookingDate);
}
