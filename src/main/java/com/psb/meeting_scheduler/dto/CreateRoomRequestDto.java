package com.psb.meeting_scheduler.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateRoomRequestDto {

    @NotNull
    private Long officeId;

    @NotBlank
    private String roomCode;

    @NotBlank
    private String roomName;

    private Integer capacity;

    private String floorNumber;
}
