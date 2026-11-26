
package com.sch.studentcollaborationhub.service;

import com.sch.studentcollaborationhub.model.Comment;
import com.sch.studentcollaborationhub.repository.CommentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommentService {

    private final CommentRepository commentRepository;

    public CommentService(CommentRepository commentRepository) {
        this.commentRepository = commentRepository;
    }

    public Comment saveComment(Comment comment) {
        return commentRepository.save(comment);
    }

    public List<Comment> getCommentsByDiscussion(Long discussionId) {
        return commentRepository.findByDiscussionIdOrderByIdAsc(discussionId);
    }
}
