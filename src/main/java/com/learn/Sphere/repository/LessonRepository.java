package com.learn.Sphere.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.learn.Sphere.entity.Lesson;

public interface LessonRepository extends JpaRepository<Lesson, Integer> {

}
