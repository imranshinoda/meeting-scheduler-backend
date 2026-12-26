package com.psb.meeting_scheduler.service;

import com.psb.meeting_scheduler.dto.CancelBookingRequestDto;
import com.psb.meeting_scheduler.dto.OverrideBookingRequestDto;
import com.psb.meeting_scheduler.dto.RoomBlockRequestDto;

public interface AdminService {

    void blockRoom(
            RoomBlockRequestDto request);

    void cancelBooking(
            CancelBookingRequestDto request);

    void overrideBooking(
            OverrideBookingRequestDto request);
}
