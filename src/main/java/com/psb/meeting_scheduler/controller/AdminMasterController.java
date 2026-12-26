package com.psb.meeting_scheduler.controller;

import com.psb.meeting_scheduler.dto.*;
import com.psb.meeting_scheduler.service.AdminMasterService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminMasterController {

    private final AdminMasterService service;

    @PostMapping("/offices")
    public ResponseEntity<ApiResponseDto>
    addOffice(
            @Valid
            @RequestBody
            CreateOfficeRequestDto request) {

        service.addOffice(request);

        return ResponseEntity.ok(
                ApiResponseDto.builder()
                        .message(
                                "Office created successfully")
                        .build());
    }

    @PutMapping("/offices/{officeId}")
    public ResponseEntity<ApiResponseDto>
    updateOffice(
            @PathVariable Long officeId,
            @RequestBody UpdateOfficeRequestDto request) {

        service.updateOffice(
                officeId,
                request);

        return ResponseEntity.ok(
                ApiResponseDto.builder()
                        .message(
                                "Office updated successfully")
                        .build());
    }

    @DeleteMapping("/offices/{officeId}")
    public ResponseEntity<ApiResponseDto>
    deleteOffice(
            @PathVariable Long officeId) {

        service.deleteOffice(
                officeId);

        return ResponseEntity.ok(
                ApiResponseDto.builder()
                        .message(
                                "Office deactivated successfully")
                        .build());
    }

    @PostMapping("/rooms")
    public ResponseEntity<ApiResponseDto>
    addRoom(
            @Valid
            @RequestBody CreateRoomRequestDto request) {

        service.addRoom(request);

        return ResponseEntity.ok(
                ApiResponseDto.builder()
                        .message(
                                "Room created successfully")
                        .build());
    }

    @PutMapping("/rooms/{roomId}")
    public ResponseEntity<ApiResponseDto>
    updateRoom(
            @PathVariable Long roomId,
            @RequestBody UpdateRoomRequestDto request) {

        service.updateRoom(
                roomId,
                request);

        return ResponseEntity.ok(
                ApiResponseDto.builder()
                        .message(
                                "Room updated successfully")
                        .build());
    }

    @DeleteMapping("/rooms/{roomId}")
    public ResponseEntity<ApiResponseDto>
    deleteRoom(
            @PathVariable Long roomId) {

        service.deleteRoom(
                roomId);

        return ResponseEntity.ok(
                ApiResponseDto.builder()
                        .message(
                                "Room deactivated successfully")
                        .build());
    }
}
