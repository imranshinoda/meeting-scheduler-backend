package com.psb.meeting_scheduler.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
@Builder
public class BookingResponseDto {

    private Long bookingId;

    private Long roomId;

    private String roomName;

    private LocalDate bookingDate;

    private LocalTime startTime;

    private LocalTime endTime;

    private String title;

    private String description;

    private String organizerName;

    private String organizerEmail;

    private String ldapUserId;

    private String status;
    
    private String message;
}
