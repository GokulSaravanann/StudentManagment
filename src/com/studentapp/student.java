package com.studentapp;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class student {
	
	private String name;
	private int age;
	private String studentId;
	private List<String> courses;
	
	public student(String name, int age, String studentId) {
		super();
		if(validateAge(age) && validateName(name) && validateStudentId(studentId)){
		this.name = name;
		this.age = age;
		this.studentId = studentId;
		courses = new ArrayList<String>();    //Initialization of courses
	}
	}
	public String getName() {
		return name;
	}


	public int getAge() {
		return age;
	}


	public String getStudentId() {
		return studentId;
	}


	public List<String> getCourses() {
		return courses;
	}
	
	void  enrollCourse(String course) {
		if(validateCourseName(course)) {
		if(!courses.contains(course)) {
			courses.add(course);
			System.out.println("Student is enrolled to "+course+" sucessfully");
			
		}else {
			System.err.println("Student is enrolled to "+course+" already");
	}
		}
	}
	
	void printStudentInfo(){
		System.out.println("======student Information");
		System.out.println("Student Name is "+name);
		System.out.println("Student Age is "+age);
		System.out.println("Student id is "+studentId);
		System.out.println("Course is "+courses);
		
		
		
	}


	@Override
	public String toString() {
		return "student [name=" + name + ", age=" + age + ", studentId=" + studentId + ", courses=" + courses + "]";
	}

	//validation methods          validation steps should be included as default for instance variables.
	public boolean validateAge(int age) {
		if(age>=18 && age<=35) {
			return true;
		}else {
		System.err.println("Invalid age!!! Student age should be between 18 to 35");	
		return false;
	}
}
	
	public boolean validateStudentId(String studentId) {
		String studentIdRegex = "G-\\d+$";
		Pattern studentIdPattern = Pattern.compile(studentIdRegex);
		Matcher studentIdMatcher = studentIdPattern.matcher(studentId);
		if(studentIdMatcher.matches()) {
			return true;
		}
	else {
		System.err.println("Invalid studentId!!! studentId should starts with G");	
		return false;
	}
	}
	
	public boolean validateName(String name) {
		String nameRegex = "^[a-zA-Z\\s]+$";  //^ denotes to be started with, \\s denotes whitespace can be included, $ end
		Pattern namePattern = Pattern.compile(nameRegex);
		Matcher nameMatcher = namePattern.matcher(name);
		if(nameMatcher.matches()) {
			return true;
		}else {
			System.err.println("Invalid name!!! Name should be alphabets");	
			return false;
		}
	}
	
	public boolean validateCourseName(String course) {
		
		if(course.equalsIgnoreCase("java") || course.equalsIgnoreCase("python") || course.equalsIgnoreCase("selenium")) {
			return true;
		}else {
			System.err.println("Invalid course!!! Courses should be valid");	
			return false;
		}
	}
	
	
	
}
