package com.sch.studentcollaborationhub.repository;

import com.sch.studentcollaborationhub.model.JoinRequest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JoinRequestRepository extends JpaRepository<JoinRequest, Long> {

    List<JoinRequest> findByProjectId(Long projectId);
}