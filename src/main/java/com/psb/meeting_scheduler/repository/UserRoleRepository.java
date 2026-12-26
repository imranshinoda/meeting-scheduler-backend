package com.psb.meeting_scheduler.repository;

import com.psb.meeting_scheduler.entity.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRoleRepository
        extends JpaRepository<UserRole, Long> {

    List<UserRole> findByLdapUserId(String ldapUserId);

    boolean existsByLdapUserIdAndRoleName(
            String ldapUserId,
            String roleName);

}
