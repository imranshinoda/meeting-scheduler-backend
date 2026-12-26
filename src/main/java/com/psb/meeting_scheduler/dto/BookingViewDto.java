package com.psb.meeting_scheduler.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class BookingViewDto {

    private Long bookingId;

    private Long roomId;

    private String roomName;

    private String officeName;

    private String bookingDate;

    private String startTime;

    private String endTime;

    private String title;

    private String organizerName;

    private String organizerEmail;

    private String status;
}
