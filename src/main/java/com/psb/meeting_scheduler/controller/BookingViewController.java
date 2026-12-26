package com.psb.meeting_scheduler.controller;

import com.psb.meeting_scheduler.dto.BookingViewDto;
import com.psb.meeting_scheduler.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class BookingViewController {

    private final BookingService bookingService;

    @GetMapping("/rooms/{roomId}/bookings")
    public ResponseEntity<List<BookingViewDto>>
    getRoomBookings(

            @PathVariable Long roomId,

            @RequestParam
            @DateTimeFormat(
                    iso = DateTimeFormat.ISO.DATE)
            LocalDate date) {

        return ResponseEntity.ok(
                bookingService.getRoomBookings(
                        roomId,
                        date));
    }
    
    @GetMapping("/rooms/{roomId}/blocks")
    public ResponseEntity<List<BookingViewDto>>
    getRoomBookingsOnly( @PathVariable Long roomId ) {

        return ResponseEntity.ok(
                bookingService.getRoomBlocks(
                        roomId));
    }

    @GetMapping("/offices/{officeId}/bookings")
    public ResponseEntity<List<BookingViewDto>>
    getOfficeBookings(

            @PathVariable Long officeId,

            @RequestParam
            @DateTimeFormat(
                    iso = DateTimeFormat.ISO.DATE)
            LocalDate date) {

        return ResponseEntity.ok(
                bookingService.getOfficeBookings(
                        officeId,
                        date));
    }
}
