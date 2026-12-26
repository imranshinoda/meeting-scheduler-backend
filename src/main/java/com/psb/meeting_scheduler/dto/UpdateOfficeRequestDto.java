package com.psb.meeting_scheduler.dto;

import lombok.Data;

@Data
public class UpdateOfficeRequestDto {

    private String officeName;

    private String address;

    private String city;

    private String state;

    private Boolean active;
}
