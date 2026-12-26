package com.psb.meeting_scheduler.service;

import com.psb.meeting_scheduler.dto.*;

public interface AdminMasterService {

    void addOffice(CreateOfficeRequestDto request);

    void updateOffice(
            Long officeId,
            UpdateOfficeRequestDto request);

    void deleteOffice(Long officeId);

    void addRoom(CreateRoomRequestDto request);

    void updateRoom(
            Long roomId,
            UpdateRoomRequestDto request);

    void deleteRoom(Long roomId);
}
