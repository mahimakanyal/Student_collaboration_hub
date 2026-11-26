package com.sch.studentcollaborationhub.service;

import com.sch.studentcollaborationhub.model.JoinRequest;
import com.sch.studentcollaborationhub.repository.JoinRequestRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JoinRequestService {

    private final JoinRequestRepository joinRequestRepository;

    public JoinRequestService(JoinRequestRepository joinRequestRepository) {
        this.joinRequestRepository = joinRequestRepository;
    }

    public JoinRequest saveRequest(JoinRequest request) {
        return joinRequestRepository.save(request);
    }

    public JoinRequest getRequestById(Long id) {
    return joinRequestRepository.findById(id).orElse(null);
}

    public List<JoinRequest> getRequestsByProject(Long projectId) {
        return joinRequestRepository.findByProjectId(projectId);
    }
}