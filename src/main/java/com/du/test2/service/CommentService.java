package com.du.test2.service;

import com.du.test2.domain.Comment;
import com.du.test2.mapper.CommentMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {

    private final CommentMapper commentMapper;

    public List<Comment> getCommentsByBookId(Long bookId) {
        return commentMapper.findByBookId(bookId);
    }

    public void addComment(Comment comment) {
        commentMapper.insert(comment);
    }

    public void deleteComment(Long commentId) {
        commentMapper.delete(commentId);
    }
}
