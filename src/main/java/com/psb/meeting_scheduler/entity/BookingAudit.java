package com.psb.meeting_scheduler.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "booking_audit")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookingAudit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "booking_id", nullable = false)
    private Booking booking;

    @Column(name = "action_type", nullable = false)
    private String actionType;

    @Column(name = "action_by", nullable = false)
    private String actionBy;

    private String remarks;

    @Column(name = "created_at")
    private LocalDateTime createdAt;
}
