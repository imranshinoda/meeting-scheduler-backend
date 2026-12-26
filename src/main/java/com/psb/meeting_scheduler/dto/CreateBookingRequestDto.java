package com.psb.meeting_scheduler.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class CreateBookingRequestDto {

    @NotNull
    private Long roomId;

    @NotNull
    private LocalDate bookingDate;

    @NotNull
    private LocalTime startTime;

    @NotNull
    private LocalTime endTime;

    @NotBlank
    private String title;

    private String description;

    @NotBlank
    private String organizerName;

    @NotBlank
    private String organizerEmail;

    @NotBlank
    private String ldapUserId;
}