package com.psb.meeting_scheduler.service.impl;

import com.psb.meeting_scheduler.dto.OfficeResponseDto;
import com.psb.meeting_scheduler.entity.Office;
import com.psb.meeting_scheduler.exception.ResourceNotFoundException;
import com.psb.meeting_scheduler.util.EntityMapper;
import com.psb.meeting_scheduler.repository.OfficeRepository;
import com.psb.meeting_scheduler.service.OfficeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OfficeServiceImpl
        implements OfficeService {

    private final OfficeRepository officeRepository;

    @Override
    public List<OfficeResponseDto> getAllOffices() {

        return officeRepository.findAll()
                .stream()
                .map(EntityMapper::toOfficeDto)
                .toList();
    }

    @Override
    public OfficeResponseDto getOffice(Long officeId) {

        Office office = officeRepository.findById(officeId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Office not found : "
                                        + officeId));

        return EntityMapper.toOfficeDto(office);
    }
}