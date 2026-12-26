package com.psb.meeting_scheduler.service.impl;

import com.psb.meeting_scheduler.dto.AvailableSlotResponseDto;
import com.psb.meeting_scheduler.dto.SlotDto;
import com.psb.meeting_scheduler.entity.Booking;
import com.psb.meeting_scheduler.entity.RoomBlock;
import com.psb.meeting_scheduler.exception.ResourceNotFoundException;
import com.psb.meeting_scheduler.repository.BookingRepository;
import com.psb.meeting_scheduler.repository.MeetingRoomRepository;
import com.psb.meeting_scheduler.repository.RoomBlockRepository;
import com.psb.meeting_scheduler.service.AvailabilityService;
import com.psb.meeting_scheduler.util.SlotUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

@Service
@RequiredArgsConstructor
public class AvailabilityServiceImpl
        implements AvailabilityService {

    private final MeetingRoomRepository roomRepository;

    private final BookingRepository bookingRepository;

    private final RoomBlockRepository roomBlockRepository;

    @Override
    public AvailableSlotResponseDto getAvailableSlots(
            Long roomId,
            LocalDate bookingDate) {

        roomRepository.findById(roomId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Room not found : " + roomId));

        Set<LocalTime> occupiedSlots =
                new TreeSet<>();

        List<Booking> bookings =
                bookingRepository.findByRoomIdAndBookingDateAndStatus(
                        roomId,
                        bookingDate,
                        "ACTIVE");

        for (Booking booking : bookings) {

            LocalTime slot =
                    booking.getStartTime();

            while (slot.isBefore(
                    booking.getEndTime())) {

                occupiedSlots.add(slot);

                slot = slot.plusMinutes(30);
            }
        }

        List<RoomBlock> roomBlocks =
                roomBlockRepository
                        .findByRoomIdAndBlockDate(
                                roomId,
                                bookingDate);

        for (RoomBlock block : roomBlocks) {

            LocalTime slot =
                    block.getStartTime();

            while (slot.isBefore(
                    block.getEndTime())) {

                occupiedSlots.add(slot);

                slot = slot.plusMinutes(30);
            }
        }

        List<SlotDto> availableSlots =
                SlotUtil.generateAllSlots()
                        .stream()
                        .filter(slot ->
                                !occupiedSlots.contains(slot))
                        .map(slot -> SlotDto.builder()
                                .startTime(slot.toString())
                                .endTime(
                                        slot.plusMinutes(30)
                                                .toString())
                                .build())
                        .toList();

        return AvailableSlotResponseDto
                .builder()
                .roomId(roomId)
                .bookingDate(
                        bookingDate.toString())
                .slots(availableSlots)
                .build();
    }
}