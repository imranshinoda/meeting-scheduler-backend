package com.psb.meeting_scheduler.controller;

import com.psb.meeting_scheduler.dto.AvailableSlotResponseDto;
import com.psb.meeting_scheduler.service.AvailabilityService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class AvailabilityController {

    private final AvailabilityService
            availabilityService;

    @GetMapping("/rooms/{roomId}/available-slots")
    public ResponseEntity<
            AvailableSlotResponseDto>
    getAvailableSlots(
            @PathVariable Long roomId,

            @RequestParam
            @DateTimeFormat(
                    iso =
                    DateTimeFormat.ISO.DATE)
            LocalDate date) {

        return ResponseEntity.ok(
                availabilityService
                        .getAvailableSlots(
                                roomId,
                                date));
    }
}