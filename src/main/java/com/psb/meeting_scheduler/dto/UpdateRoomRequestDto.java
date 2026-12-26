package com.psb.meeting_scheduler.dto;

import lombok.Data;

@Data
public class UpdateRoomRequestDto {

    private String roomName;

    private Integer capacity;

    private String floorNumber;

    private Boolean active;
}
