package com.psb.meeting_scheduler.repository;

import com.psb.meeting_scheduler.entity.RoomBlock;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface RoomBlockRepository
        extends JpaRepository<RoomBlock, Long> {

    List<RoomBlock> findByRoomId(Long roomId);

    List<RoomBlock> findByRoomIdAndBlockDate(
            Long roomId,
            LocalDate blockDate);

}
