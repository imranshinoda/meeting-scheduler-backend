package com.psb.meeting_scheduler.service;

import com.psb.meeting_scheduler.dto.OfficeResponseDto;

import java.util.List;

public interface OfficeService {

    List<OfficeResponseDto> getAllOffices();

    OfficeResponseDto getOffice(Long officeId);
}
