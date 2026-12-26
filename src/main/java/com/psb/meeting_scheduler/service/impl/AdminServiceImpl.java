package com.psb.meeting_scheduler.service.impl;

import com.psb.meeting_scheduler.dto.CancelBookingRequestDto;
import com.psb.meeting_scheduler.dto.OverrideBookingRequestDto;
import com.psb.meeting_scheduler.dto.RoomBlockRequestDto;
import com.psb.meeting_scheduler.entity.Booking;
import com.psb.meeting_scheduler.entity.BookingAudit;
import com.psb.meeting_scheduler.entity.MeetingRoom;
import com.psb.meeting_scheduler.entity.RoomBlock;
import com.psb.meeting_scheduler.exception.ResourceNotFoundException;
import com.psb.meeting_scheduler.exception.UnauthorizedException;
import com.psb.meeting_scheduler.repository.BookingAuditRepository;
import com.psb.meeting_scheduler.repository.BookingRepository;
import com.psb.meeting_scheduler.repository.MeetingRoomRepository;
import com.psb.meeting_scheduler.repository.RoomBlockRepository;
import com.psb.meeting_scheduler.repository.UserRoleRepository;
import com.psb.meeting_scheduler.service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AdminServiceImpl
        implements AdminService {

    private final UserRoleRepository userRoleRepository;

    private final MeetingRoomRepository roomRepository;

    private final RoomBlockRepository roomBlockRepository;

    private final BookingRepository bookingRepository;

    private final BookingAuditRepository auditRepository;

    private void validateAdmin(
            String ldapUserId) {

        /*boolean isAdmin =
                userRoleRepository
                        .existsByLdapUserIdAndRoleName(
                                ldapUserId,
                                "ADMIN");

        if (!isAdmin) {

            throw new UnauthorizedException(
                    "User is not admin");
        }*/
    	
    }

    @Override
    public void blockRoom(
            RoomBlockRequestDto request) {

        validateAdmin(
                request.getAdminUserId());

        MeetingRoom room =
                roomRepository.findById(
                                request.getRoomId())
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Room not found"));

        RoomBlock roomBlock =
                RoomBlock.builder()
                        .room(room)
                        .blockDate(
                                request.getBlockDate())
                        .startTime(
                                request.getStartTime())
                        .endTime(
                                request.getEndTime())
                        .reason(
                                request.getReason())
                        .createdBy(
                                request.getAdminUserId())
                        .build();

        roomBlockRepository.save(roomBlock);
    }

    @Override
    public void cancelBooking(
            CancelBookingRequestDto request) {

        validateAdmin(
                request.getAdminUserId());

        Booking booking =
                bookingRepository.findById(
                                request.getBookingId())
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Booking not found"));

        booking.setStatus(
                "CANCELLED");

        bookingRepository.save(
                booking);

        BookingAudit audit =
                BookingAudit.builder()
                        .booking(booking)
                        .actionType(
                                "ADMIN_CANCEL")
                        .actionBy(
                                request.getAdminUserId())
                        .remarks(
                                request.getRemarks())
                        .build();

        auditRepository.save(
                audit);
    }

    @Override
    public void overrideBooking(
            OverrideBookingRequestDto request) {

        validateAdmin(
                request.getAdminUserId());

        Booking booking =
                bookingRepository.findById(
                                request.getBookingId())
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Booking not found"));

        booking.setStatus(
                "OVERRIDDEN");

        bookingRepository.save(
                booking);

        BookingAudit audit =
                BookingAudit.builder()
                        .booking(booking)
                        .actionType(
                                "ADMIN_OVERRIDE")
                        .actionBy(
                                request.getAdminUserId())
                        .remarks(
                                request.getRemarks())
                        .build();

        auditRepository.save(
                audit);
    }
}