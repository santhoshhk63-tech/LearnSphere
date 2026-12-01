package com.learn.Sphere.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.learn.Sphere.entity.Comments;

public interface CommentRepository extends JpaRepository<Comments, Integer> {

}
