package com.learn.Sphere.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.learn.Sphere.entity.Course;
import com.learn.Sphere.entity.Lesson;
import com.learn.Sphere.repository.CourseRepository;
import com.learn.Sphere.repository.LessonRepository;


@Service
public class StudentServicesImplementation implements StudentServices {
	
	@Autowired
	LessonRepository lessonrepo;
	
	@Autowired
	CourseRepository courserepo;
	
	
	

	@Override
	public Lesson getLesson(int lessonId) {
		
		return lessonrepo.findById(lessonId).get();
		
	}




	@Override
	public List<Course> getAllCourses() {
		
		return courserepo.findAll();
	}




	



	
         
	
}
