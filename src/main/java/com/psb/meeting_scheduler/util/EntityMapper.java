package com.psb.meeting_scheduler.util;

import com.psb.meeting_scheduler.dto.MeetingRoomResponseDto;
import com.psb.meeting_scheduler.dto.OfficeResponseDto;
import com.psb.meeting_scheduler.entity.MeetingRoom;
import com.psb.meeting_scheduler.entity.Office;

public final class EntityMapper {

    private EntityMapper() {
    }

    public static OfficeResponseDto toOfficeDto(Office office) {

        return OfficeResponseDto.builder()
                .id(office.getId())
                .officeCode(office.getOfficeCode())
                .officeName(office.getOfficeName())
                .address(office.getAddress())
                .city(office.getCity())
                .state(office.getState())
                .active(office.getActive())
                .build();
    }

    public static MeetingRoomResponseDto toRoomDto(
            MeetingRoom room) {

        return MeetingRoomResponseDto.builder()
                .id(room.getId())
                .roomCode(room.getRoomCode())
                .roomName(room.getRoomName())
                .capacity(room.getCapacity())
                .floorNumber(room.getFloorNumber())
                .active(room.getActive())
                .build();
    }
}
