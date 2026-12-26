package com.psb.meeting_scheduler.service;

import java.time.LocalDate;
import java.util.List;

import com.psb.meeting_scheduler.dto.BookingResponseDto;
import com.psb.meeting_scheduler.dto.BookingViewDto;
import com.psb.meeting_scheduler.dto.CreateBookingRequestDto;

public interface BookingService {

    BookingResponseDto createBooking(
            CreateBookingRequestDto request);

    BookingResponseDto getBooking(
            Long bookingId);

    List<BookingResponseDto> getUserBookings(
            String ldapUserId);

    List<BookingResponseDto> getBookingsByDate(
            LocalDate bookingDate);

    void cancelBooking(Long bookingId);
    
    List<BookingViewDto> getRoomBookings(
            Long roomId,
            LocalDate bookingDate);
    
    List<BookingViewDto> getRoomBlocks(
            Long roomId);

    List<BookingViewDto> getOfficeBookings(
            Long officeId,
            LocalDate bookingDate);
}
