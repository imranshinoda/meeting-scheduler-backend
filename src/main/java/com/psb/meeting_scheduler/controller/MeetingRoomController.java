package com.psb.meeting_scheduler.controller;

import com.psb.meeting_scheduler.dto.MeetingRoomResponseDto;
import com.psb.meeting_scheduler.service.MeetingRoomService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class MeetingRoomController {

    private final MeetingRoomService roomService;

    /**
     * Get rooms for a specific office
     *
     * GET /api/offices/{officeId}/rooms
     */
    @GetMapping("/offices/{officeId}/rooms")
    public ResponseEntity<List<MeetingRoomResponseDto>>
    getRoomsByOffice(@PathVariable Long officeId) {

        return ResponseEntity.ok(
                roomService.getRoomsByOffice(officeId)
        );
    }

    /**
     * Get room details
     *
     * GET /api/rooms/{roomId}
     */
    @GetMapping("/rooms/{roomId}")
    public ResponseEntity<MeetingRoomResponseDto>
    getRoom(@PathVariable Long roomId) {

        return ResponseEntity.ok(
                roomService.getRoom(roomId)
        );
    }
}
