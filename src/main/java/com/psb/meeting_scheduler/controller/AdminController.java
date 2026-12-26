package com.psb.meeting_scheduler.controller;

import com.psb.meeting_scheduler.dto.CancelBookingRequestDto;
import com.psb.meeting_scheduler.dto.OverrideBookingRequestDto;
import com.psb.meeting_scheduler.dto.RoomBlockRequestDto;
import com.psb.meeting_scheduler.service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;

    @PostMapping("/room/block")
    public ResponseEntity<String> blockRoom(
            @RequestBody
            RoomBlockRequestDto request) {

        adminService.blockRoom(request);

        return ResponseEntity.ok(
                "Room blocked successfully");
    }

    @PostMapping("/booking/cancel")
    public ResponseEntity<String> cancelBooking(
            @RequestBody
            CancelBookingRequestDto request) {

        adminService.cancelBooking(request);

        return ResponseEntity.ok(
                "Booking cancelled successfully");
    }

    @PostMapping("/booking/override")
    public ResponseEntity<String> overrideBooking(
            @RequestBody
            OverrideBookingRequestDto request) {

        adminService.overrideBooking(request);

        return ResponseEntity.ok(
                "Booking overridden successfully");
    }
}