package com.psb.meeting_scheduler.repository;

import com.psb.meeting_scheduler.entity.Office;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface OfficeRepository extends JpaRepository<Office, Long> {

    Optional<Office> findByOfficeCode(String officeCode);

}
