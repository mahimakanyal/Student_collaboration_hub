package com.sch.studentcollaborationhub.repository;

import com.sch.studentcollaborationhub.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
}