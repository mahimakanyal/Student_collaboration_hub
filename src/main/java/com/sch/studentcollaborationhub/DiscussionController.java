
package com.sch.studentcollaborationhub;

import com.sch.studentcollaborationhub.model.Discussion;
import com.sch.studentcollaborationhub.model.Comment;
import com.sch.studentcollaborationhub.service.DiscussionService;
import com.sch.studentcollaborationhub.service.CommentService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class DiscussionController {

    private final DiscussionService discussionService;
    private final CommentService commentService;

    public DiscussionController(
            DiscussionService discussionService,
            CommentService commentService) {
        this.discussionService = discussionService;
        this.commentService = commentService;
    }

    @GetMapping("/discussions")
    public String discussions(Model model) {

        model.addAttribute(
                "discussions",
                discussionService.getAllDiscussions()
        );

        java.util.Map<Long, java.util.List<Comment>> commentsByDiscussion =
        new java.util.HashMap<>();

for (Discussion discussion : discussionService.getAllDiscussions()) {

    commentsByDiscussion.put(
            discussion.getId(),
            commentService.getCommentsByDiscussion(discussion.getId())
    );
}

model.addAttribute("commentsByDiscussion", commentsByDiscussion);

        return "discussions";
    }

    @PostMapping("/discussions/add")
    public String addDiscussion(@ModelAttribute Discussion discussion) {
        discussionService.saveDiscussion(discussion);
        return "redirect:/discussions";
    }

    @PostMapping("/discussions/{id}/comment")
    public String addComment(
            @PathVariable Long id,
            @RequestParam String studentName,
            @RequestParam String content) {

        Discussion discussion =
                discussionService.getDiscussionById(id);

        Comment comment = new Comment();
        comment.setStudentName(studentName);
        comment.setContent(content);
        comment.setDiscussion(discussion);

        commentService.saveComment(comment);

        return "redirect:/discussions";
    }
}
