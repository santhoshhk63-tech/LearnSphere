package com.learn.Sphere.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.learn.Sphere.Services.StudentServices;
import com.learn.Sphere.entity.Course;
import com.learn.Sphere.entity.Lesson;

@Controller
public class StudentController {
	
	@Autowired
	StudentServices service;
	
	
	@PostMapping("/goToLesson")
	public String myLesson(@RequestParam("lessonId")int lessonId,Model model) {
		Lesson lesson=service.getLesson(lessonId);
		model.addAttribute("lesson",lesson);
		System.out.println(lesson);
		return"myLesson";
	}
	@GetMapping("/goToBuyCourses")
	public String purchase(Model model){
	List<Course>courses= service.getAllCourses();
	model.addAttribute("courses",courses);
	System.out.println(courses);
	return "purchase";
	
	}
	
	
      
}
