package com.learn.Sphere.Services;

import java.util.List;

import com.learn.Sphere.entity.Comments;

public interface CommentService {
      List<Comments> commentList(); 
      String addComment(Comments comment);
}
