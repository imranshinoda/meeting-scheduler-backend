package com.psb.meeting_scheduler.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class OfficeResponseDto {


	private Long id;

    private String officeCode;

    private String officeName;

    private String city;
    
    private String address;

    private String state;

    private Boolean active;
    
    
}