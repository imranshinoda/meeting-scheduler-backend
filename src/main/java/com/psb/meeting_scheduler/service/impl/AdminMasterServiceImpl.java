package com.psb.meeting_scheduler.service.impl;

import com.psb.meeting_scheduler.dto.*;
import com.psb.meeting_scheduler.entity.MeetingRoom;
import com.psb.meeting_scheduler.entity.Office;
import com.psb.meeting_scheduler.exception.ResourceNotFoundException;
import com.psb.meeting_scheduler.repository.MeetingRoomRepository;
import com.psb.meeting_scheduler.repository.OfficeRepository;
import com.psb.meeting_scheduler.service.AdminMasterService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AdminMasterServiceImpl
        implements AdminMasterService {

    private final OfficeRepository officeRepository;

    private final MeetingRoomRepository roomRepository;

    @Override
    public void addOffice(
            CreateOfficeRequestDto request) {

        Office office = Office.builder()
                .officeCode(
                        request.getOfficeCode())
                .officeName(
                        request.getOfficeName())
                .address(
                        request.getAddress())
                .city(
                        request.getCity())
                .state(
                        request.getState())
                .active(true)
                .build();

        officeRepository.save(office);
    }

    @Override
    public void updateOffice(
            Long officeId,
            UpdateOfficeRequestDto request) {

        Office office =
                officeRepository.findById(
                                officeId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Office not found"));

        if (request.getOfficeName() != null) {
            office.setOfficeName(
                    request.getOfficeName());
        }

        if (request.getAddress() != null) {
            office.setAddress(
                    request.getAddress());
        }

        if (request.getCity() != null) {
            office.setCity(
                    request.getCity());
        }

        if (request.getState() != null) {
            office.setState(
                    request.getState());
        }

        if (request.getActive() != null) {
            office.setActive(
                    request.getActive());
        }

        officeRepository.save(office);
    }

    @Override
    public void deleteOffice(Long officeId) {

        Office office =
                officeRepository.findById(
                                officeId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Office not found"));

        office.setActive(false);
        officeRepository.save(office);
        //officeRepository.deleteById(officeId);
    }

    @Override
    public void addRoom(
            CreateRoomRequestDto request) {

        Office office =
                officeRepository.findById(
                                request.getOfficeId())
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Office not found"));

        MeetingRoom room =
                MeetingRoom.builder()
                        .office(office)
                        .roomCode(
                                request.getRoomCode())
                        .roomName(
                                request.getRoomName())
                        .capacity(
                                request.getCapacity())
                        .floorNumber(
                                request.getFloorNumber())
                        .active(true)
                        .build();

        roomRepository.save(room);
    }

    @Override
    public void updateRoom(
            Long roomId,
            UpdateRoomRequestDto request) {

        MeetingRoom room =
                roomRepository.findById(roomId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Room not found"));

        if (request.getRoomName() != null) {
            room.setRoomName(
                    request.getRoomName());
        }

        if (request.getCapacity() != null) {
            room.setCapacity(
                    request.getCapacity());
        }

        if (request.getFloorNumber() != null) {
            room.setFloorNumber(
                    request.getFloorNumber());
        }

        if (request.getActive() != null) {
            room.setActive(
                    request.getActive());
        }

        roomRepository.save(room);
    }

    @Override
    public void deleteRoom(Long roomId) {

        MeetingRoom room =
                roomRepository.findById(roomId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Room not found"));

        room.setActive(false);

        roomRepository.save(room);
    }
}
