package com.learn.Sphere.Services;

import java.util.List;

import com.learn.Sphere.entity.Course;
import com.learn.Sphere.entity.Lesson;

public interface StudentServices {
	Lesson getLesson(int lessonId);
	List<Course> getAllCourses();
}
