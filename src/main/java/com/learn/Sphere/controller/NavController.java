package com.learn.Sphere.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class NavController {
	

	//open Home page
	@GetMapping("/index")
	public String index() {
		return"index";
	}
	//open login page
	@GetMapping("/login")
	public String login() {
		return"login";
	}
	@GetMapping("/register")
	public String register() {
		return"register";
	}
	@GetMapping("/")
	public String home() {
		return"home";
	}
	@GetMapping("/createCourse")
	public String createCourse() {
		return "createCourse";
	}
	@GetMapping("/addLesson")
	public String addLesson() {
		return"addLesson";
	}
	@GetMapping("/studentHome")
	public String studentHome() {
		return"studentHome";
	}
	@GetMapping("/trainerHome")
	public String trainerHome() {
		return"trainerHome";
	}
	@GetMapping("/courses")
	public String courses() {
		return"courses";
	}
	@GetMapping("/purchase")
	public String purchase() {
		return "purchase";
	}
	@GetMapping("/myCourses")
	public String myCourses() {
		return "myCourses";
	}
	@GetMapping("/demoLesson")
	public String demoLesson() {
		return"demoLesson";
	}
	@GetMapping("/myLesson")
	public String myLesson() {
		return"myLesson";
	}
	

	
	

}
