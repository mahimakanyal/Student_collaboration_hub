package com.sch.studentcollaborationhub.repository;

import com.sch.studentcollaborationhub.model.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
}