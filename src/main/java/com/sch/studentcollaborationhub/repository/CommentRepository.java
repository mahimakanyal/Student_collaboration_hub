package com.sch.studentcollaborationhub.repository;

import com.sch.studentcollaborationhub.model.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {

    List<Comment> findByDiscussionIdOrderByIdAsc(Long discussionId);
}