package com.psb.meeting_scheduler.service;

import com.psb.meeting_scheduler.dto.MeetingRoomResponseDto;

import java.util.List;

public interface MeetingRoomService {

    List<MeetingRoomResponseDto> getRoomsByOffice(
            Long officeId);

    MeetingRoomResponseDto getRoom(Long roomId);
}
