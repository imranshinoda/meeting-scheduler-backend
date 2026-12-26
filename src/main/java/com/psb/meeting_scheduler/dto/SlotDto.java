package com.psb.meeting_scheduler.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SlotDto {

    private String startTime;

    private String endTime;
}
