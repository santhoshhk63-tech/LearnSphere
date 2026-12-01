package com.learn.Sphere.Services;

import java.util.List;

import javax.xml.stream.events.Comment;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.learn.Sphere.entity.Comments;
import com.learn.Sphere.repository.CommentRepository;

@Service
public class CommentServiceImplementation implements CommentService {

	@Autowired
	CommentRepository commentRpo;

	@Override
	public List<Comments> commentList() {
		
		return commentRpo.findAll() ;
	}

	@Override
	public String addComment(Comments comment) {
		commentRpo.save(comment);
		return "comment added";
	}
	
	
	

}
