package com.psb.meeting_scheduler.dto;

import lombok.Data;

@Data
public class OverrideBookingRequestDto {

    private Long bookingId;

    private String adminUserId;

    private String remarks;
}