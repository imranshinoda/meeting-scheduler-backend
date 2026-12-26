package com.psb.meeting_scheduler.service;

import com.psb.meeting_scheduler.dto.AvailableSlotResponseDto;

import java.time.LocalDate;

public interface AvailabilityService {

    AvailableSlotResponseDto getAvailableSlots(
            Long roomId,
            LocalDate bookingDate);
}