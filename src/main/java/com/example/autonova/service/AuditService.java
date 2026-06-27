package com.example.autonova.service;

import com.example.autonova.entity.AuditLog;
import com.example.autonova.repository.AuditLogRepository;
import org.springframework.stereotype.Service;

@Service
public class AuditService {

    private final AuditLogRepository auditLogRepository;

    public AuditService(AuditLogRepository auditLogRepository) {
        this.auditLogRepository = auditLogRepository;
    }

    public void log(String user, String action, String details) {
        AuditLog log = new AuditLog();
        log.setUserEmail(user);
        log.setAction(action);
        log.setDetails(details);
        auditLogRepository.save(log);
    }
}
