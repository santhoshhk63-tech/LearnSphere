package com.learn.Sphere.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.learn.Sphere.entity.Course;

public interface CourseRepository extends JpaRepository<Course ,Integer > {

}
