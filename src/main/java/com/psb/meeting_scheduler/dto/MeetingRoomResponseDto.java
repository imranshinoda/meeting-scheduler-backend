package com.psb.meeting_scheduler.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class MeetingRoomResponseDto {

    private Long id;

    private String roomCode;

    private String roomName;

    private Integer capacity;

    private String floorNumber;

    private Boolean active;
}
