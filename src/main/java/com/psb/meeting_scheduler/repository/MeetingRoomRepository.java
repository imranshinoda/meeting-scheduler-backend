package com.psb.meeting_scheduler.repository;

import com.psb.meeting_scheduler.entity.MeetingRoom;

import jakarta.persistence.LockModeType;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MeetingRoomRepository
        extends JpaRepository<MeetingRoom, Long> {

    List<MeetingRoom> findByOfficeId(Long officeId);

    List<MeetingRoom> findByOfficeIdAndActiveTrue(Long officeId);

    Optional<MeetingRoom> findByRoomCode(String roomCode);
    
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
           select r
           from MeetingRoom r
           where r.id = :roomId
           """)
    Optional<MeetingRoom> lockRoom(
            @Param("roomId") Long roomId);

}
