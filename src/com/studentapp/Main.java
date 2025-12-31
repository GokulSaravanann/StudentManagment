package com.studentapp;

public class Main {

	public static void main(String[] args) {
		
		
		System.out.println("**********Student Management Application**********");
		
		student s1;
		
		s1 = new student("gokul",34,"G-12");
		s1.enrollCourse("Java");
		s1.enrollCourse("Java123");
		s1.enrollCourse("python");
		
		s1.printStudentInfo();
		
	//	System.out.println(s1);
		
		student s2 = new student("Bhos",27,"G-15");
		s2.enrollCourse("python");
		s2.enrollCourse("selenium");
		
		s2.printStudentInfo();
		
	//	System.out.println(s2);
		
		student s3 = new student("Devs",28,"G-19");
		s2.enrollCourse("python");
		s2.enrollCourse("selenium");
		
		s3.printStudentInfo();
		
	//	System.out.println(s3);
	

	}

}
