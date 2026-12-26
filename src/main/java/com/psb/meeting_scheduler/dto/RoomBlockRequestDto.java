package com.psb.meeting_scheduler.dto;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class RoomBlockRequestDto {

    private Long roomId;

    private LocalDate blockDate;

    private LocalTime startTime;

    private LocalTime endTime;

    private String reason;

    private String adminUserId;
}