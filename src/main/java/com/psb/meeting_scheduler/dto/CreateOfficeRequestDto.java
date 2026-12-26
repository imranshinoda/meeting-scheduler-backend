package com.psb.meeting_scheduler.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CreateOfficeRequestDto {

    @NotBlank
    private String officeCode;

    @NotBlank
    private String officeName;

    private String address;

    private String city;

    private String state;
}
