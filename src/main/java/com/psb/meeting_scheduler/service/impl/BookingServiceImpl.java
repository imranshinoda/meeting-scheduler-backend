package com.psb.meeting_scheduler.service.impl;

import com.psb.meeting_scheduler.dto.BookingResponseDto;
import com.psb.meeting_scheduler.dto.BookingViewDto;
import com.psb.meeting_scheduler.dto.CreateBookingRequestDto;
import com.psb.meeting_scheduler.entity.Booking;
import com.psb.meeting_scheduler.entity.MeetingRoom;
import com.psb.meeting_scheduler.entity.RoomBlock;
import com.psb.meeting_scheduler.exception.ResourceNotFoundException;
import com.psb.meeting_scheduler.exception.SlotAlreadyBookedException;
import com.psb.meeting_scheduler.repository.BookingRepository;
import com.psb.meeting_scheduler.repository.MeetingRoomRepository;
import com.psb.meeting_scheduler.repository.OfficeRepository;
import com.psb.meeting_scheduler.repository.RoomBlockRepository;
import com.psb.meeting_scheduler.service.BookingService;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingServiceImpl
        implements BookingService {

    private final BookingRepository bookingRepository;
    private final OfficeRepository officeRepository;
    private final MeetingRoomRepository roomRepository;
    private final RoomBlockRepository blockRepository;

    @Override
    @Transactional
    public BookingResponseDto createBooking(
            CreateBookingRequestDto request) {

        /*
         * Acquire DB lock.
         *
         * Concurrent requests for same room
         * must wait.
         */
        MeetingRoom room =
                roomRepository.lockRoom(
                        request.getRoomId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Room not found"));

        List<Booking> conflicts =
                bookingRepository
                        .findConflictingBookings(
                                room.getId(),
                                request.getBookingDate(),
                                request.getStartTime(),
                                request.getEndTime());

        if (!conflicts.isEmpty()) {

            throw new SlotAlreadyBookedException(
                    "Selected slot already booked");
        }

        Booking booking = Booking.builder()
                .room(room)
                .bookingDate(
                        request.getBookingDate())
                .startTime(
                        request.getStartTime())
                .endTime(
                        request.getEndTime())
                .title(
                        request.getTitle())
                .description(
                        request.getDescription())
                .organizerName(
                        request.getOrganizerName())
                .organizerEmail(
                        request.getOrganizerEmail())
                .ldapUserId(
                        request.getLdapUserId())
                .status("ACTIVE")
                .build();

        bookingRepository.save(booking);

        return map(booking);
    }
    
    @Override
    public BookingResponseDto getBooking(
            Long bookingId) {

        Booking booking =
                bookingRepository.findById(bookingId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Booking not found"));

        return map(booking);
    }

    @Override
    public List<BookingResponseDto> getUserBookings(
            String ldapUserId) {

        return bookingRepository
                .findByLdapUserId(ldapUserId)
                .stream()
                .map(this::map)
                .toList();
    }

    @Override
    public List<BookingResponseDto> getBookingsByDate(
            LocalDate bookingDate) {

        return bookingRepository
                .findByBookingDate(bookingDate)
                .stream()
                .map(this::map)
                .toList();
    }

    @Override
    public void cancelBooking(Long bookingId) {

        Booking booking =
                bookingRepository.findById(bookingId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Booking not found"));

        booking.setStatus("CANCELLED");

        bookingRepository.save(booking);
    }

    private BookingResponseDto map(
            Booking booking) {

        return BookingResponseDto.builder()
                .bookingId(
                        booking.getId())
                .roomId(
                        booking.getRoom().getId())
                .roomName(
                        booking.getRoom().getRoomName())
                .bookingDate(
                        booking.getBookingDate())
                .startTime(
                        booking.getStartTime())
                .endTime(
                        booking.getEndTime())
                .title(
                        booking.getTitle())
                .description(
                        booking.getDescription())
                .organizerName(
                        booking.getOrganizerName())
                .organizerEmail(
                        booking.getOrganizerEmail())
                .ldapUserId(
                        booking.getLdapUserId())
                .status(
                        booking.getStatus())
                .build();
    }
    
    @Override
    public List<BookingViewDto> getRoomBookings(
            Long roomId,
            LocalDate bookingDate) {

        roomRepository.findById(roomId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Room not found : " + roomId));

        return bookingRepository
                .findByRoomIdAndBookingDate(
                        roomId,
                        bookingDate)
                .stream()
                .map(this::mapToViewDto)
                .toList();
    }
    
    @Override
    public List<BookingViewDto> getOfficeBookings(
            Long officeId,
            LocalDate bookingDate) {

        officeRepository.findById(officeId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Office not found : " + officeId));

        return bookingRepository
                .findOfficeBookings(
                        officeId,
                        bookingDate)
                .stream()
                .map(this::mapToViewDto)
                .toList();
    }
    
    private BookingViewDto mapToViewDto(
            Booking booking) {

        return BookingViewDto.builder()
                .bookingId(
                        booking.getId())

                .roomId(
                        booking.getRoom().getId())

                .roomName(
                        booking.getRoom().getRoomName())

                .officeName(
                        booking.getRoom()
                                .getOffice()
                                .getOfficeName())

                .bookingDate(
                        booking.getBookingDate()
                                .toString())

                .startTime(
                        booking.getStartTime()
                                .toString())

                .endTime(
                        booking.getEndTime()
                                .toString())

                .title(
                        booking.getTitle())

                .organizerName(
                        booking.getOrganizerName())

                .organizerEmail(
                        booking.getOrganizerEmail())

                .status(
                        booking.getStatus())

                .build();
    }

	@Override
	public List<BookingViewDto> getRoomBlocks(Long roomId) {
		roomRepository.findById(roomId)
        .orElseThrow(() ->
                new ResourceNotFoundException(
                        "Room not found : " + roomId));

		return blockRepository
				.findByRoomId(roomId)
				.stream()
				.map(this::mapToBlockDto)
				.toList();
	}
	
	private BookingViewDto mapToBlockDto(
			RoomBlock booking) {

        return BookingViewDto.builder()
                .bookingId(
                        booking.getId())

                .roomId(
                        booking.getRoom().getId())

                .roomName(
                        booking.getRoom().getRoomName())

                .officeName(
                        booking.getRoom()
                                .getOffice()
                                .getOfficeName())

                .bookingDate(
                        booking.getBlockDate()
                                .toString())

                .startTime(
                        booking.getStartTime()
                                .toString())

                .endTime(
                        booking.getEndTime()
                                .toString())

                .status(
                        booking.getReason())

                .build();
    }
}