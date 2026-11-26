package com.sch.studentcollaborationhub.service;

import com.sch.studentcollaborationhub.model.Discussion;
import com.sch.studentcollaborationhub.repository.DiscussionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DiscussionService {

    private final DiscussionRepository discussionRepository;

    public DiscussionService(DiscussionRepository discussionRepository) {
        this.discussionRepository = discussionRepository;
    }

    public Discussion saveDiscussion(Discussion discussion) {
        return discussionRepository.save(discussion);
    }

    public List<Discussion> getAllDiscussions() {
        return discussionRepository.findAll();
    }
    public Discussion getDiscussionById(Long id) {
    return discussionRepository.findById(id)
            .orElseThrow(() ->
                    new RuntimeException("Discussion not found"));
}
}