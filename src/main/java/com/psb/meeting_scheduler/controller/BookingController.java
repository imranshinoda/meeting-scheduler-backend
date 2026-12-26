package com.psb.meeting_scheduler.controller;

import com.psb.meeting_scheduler.dto.BookingResponseDto;
import com.psb.meeting_scheduler.dto.CreateBookingRequestDto;
import com.psb.meeting_scheduler.service.BookingService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;

    @PostMapping
    public ResponseEntity<BookingResponseDto>
    createBooking(
            @Valid
            @RequestBody
            CreateBookingRequestDto request) {
    	
    	System.out.println(">>> createBooking controller invoked");
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(
                        bookingService
                                .createBooking(
                                        request));
    }
    
    @GetMapping("/{bookingId}")
    public ResponseEntity<BookingResponseDto>
    getBooking(
            @PathVariable Long bookingId) {

        return ResponseEntity.ok(
                bookingService.getBooking(
                        bookingId));
    }

    @GetMapping("/user/{ldapUserId}")
    public ResponseEntity<List<BookingResponseDto>>
    getUserBookings(
            @PathVariable String ldapUserId) {

        return ResponseEntity.ok(
                bookingService.getUserBookings(
                        ldapUserId));
    }

    @GetMapping("/date/{bookingDate}")
    public ResponseEntity<List<BookingResponseDto>>
    getBookingsByDate(
            @PathVariable
            @DateTimeFormat(
                    iso = DateTimeFormat.ISO.DATE)
            LocalDate bookingDate) {

        return ResponseEntity.ok(
                bookingService.getBookingsByDate(
                        bookingDate));
    }

    @DeleteMapping("/{bookingId}")
    public ResponseEntity<Void>
    cancelBooking(
            @PathVariable Long bookingId) {

        bookingService.cancelBooking(
                bookingId);

        return ResponseEntity.noContent()
                .build();
    }
}
