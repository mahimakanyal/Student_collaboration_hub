package com.sch.studentcollaborationhub.repository;

import com.sch.studentcollaborationhub.model.Discussion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DiscussionRepository extends JpaRepository<Discussion, Long> {
}