package com.example.autonova.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "audit_logs")
@Getter
@Setter
public class AuditLog extends BaseEntity {

    private String action;

    @Column(name = "user_email")
    private String userEmail;

    @Column(name = "entity_name")
    private String entityName;

    @Column(name = "entity_id")
    private Long entityId;

    private String details;

    private LocalDateTime timestamp = LocalDateTime.now();
}
