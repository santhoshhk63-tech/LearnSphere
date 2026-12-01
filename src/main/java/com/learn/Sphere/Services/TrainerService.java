package com.learn.Sphere.Services;

import java.util.List;

import com.learn.Sphere.entity.Course;
import com.learn.Sphere.entity.Lesson;

public interface TrainerService {
     public String addCourse(Course course);
     
     public String addLesson(Lesson lesson);
     
     public Course getCourse(int courseId);
     
     public List<Course> courseList();
}
