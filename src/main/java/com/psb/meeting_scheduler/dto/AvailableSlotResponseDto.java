package com.psb.meeting_scheduler.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class AvailableSlotResponseDto {

    private Long roomId;

    private String bookingDate;

    private List<SlotDto> slots;
}