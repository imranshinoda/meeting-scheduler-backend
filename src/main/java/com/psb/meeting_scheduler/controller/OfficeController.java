package com.psb.meeting_scheduler.controller;

import com.psb.meeting_scheduler.dto.OfficeResponseDto;
import com.psb.meeting_scheduler.service.OfficeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/offices")
@RequiredArgsConstructor
public class OfficeController {

    private final OfficeService officeService;

    /**
     * Get all offices
     *
     * GET /api/offices
     */
    @GetMapping
    public ResponseEntity<List<OfficeResponseDto>> getAllOffices() {

        return ResponseEntity.ok(
                officeService.getAllOffices()
        );
    }

    /**
     * Get office by id
     *
     * GET /api/offices/{officeId}
     */
    @GetMapping("/{officeId}")
    public ResponseEntity<OfficeResponseDto> getOffice(
            @PathVariable Long officeId) {

        return ResponseEntity.ok(
                officeService.getOffice(officeId)
        );
    }
}
