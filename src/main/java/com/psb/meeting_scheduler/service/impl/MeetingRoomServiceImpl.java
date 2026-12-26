package com.psb.meeting_scheduler.service.impl;

import com.psb.meeting_scheduler.dto.MeetingRoomResponseDto;
import com.psb.meeting_scheduler.entity.MeetingRoom;
import com.psb.meeting_scheduler.exception.ResourceNotFoundException;
import com.psb.meeting_scheduler.util.EntityMapper;
import com.psb.meeting_scheduler.repository.MeetingRoomRepository;
import com.psb.meeting_scheduler.repository.OfficeRepository;
import com.psb.meeting_scheduler.service.MeetingRoomService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MeetingRoomServiceImpl
        implements MeetingRoomService {

    private final MeetingRoomRepository roomRepository;

    private final OfficeRepository officeRepository;

    @Override
    public List<MeetingRoomResponseDto> getRoomsByOffice(
            Long officeId) {

        if (!officeRepository.existsById(officeId)) {

            throw new ResourceNotFoundException(
                    "Office not found : " + officeId);
        }

        return roomRepository
                .findByOfficeId(officeId)
                .stream()
                .map(EntityMapper::toRoomDto)
                .toList();
    }

    @Override
    public MeetingRoomResponseDto getRoom(Long roomId) {

        MeetingRoom room = roomRepository
                .findById(roomId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Room not found : "
                                        + roomId));

        return EntityMapper.toRoomDto(room);
    }
}