package com.studentapp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Main_console_Input {

	public static List<student> studentList;
	public static Scanner Scanner;
	
	public static void main(String[] args) {
		
		System.out.println("**********Student Management **********");
		studentList = new ArrayList<student>();
		
		Scanner = new Scanner(System.in);
		
		System.out.println("!!select any one option");
		while(true) {
		System.out.println("**********Welcome**********");
		System.out.println("1. Register a student");
		System.out.println("2. Find a student with studentId");
		System.out.println("3. List all student information");
		System.out.println("4. List student information in sorted order");
		System.out.println("5. Exit");
		
		int option = Scanner.nextInt();
		
		switch(option) {
		case 1: enrollStudent(Scanner);
		break;
		case 2: findStudentById(Scanner);
		break;
		case 3: printAllStudentData();
		break;
		case 4: sortByName();
		break;
		case 5: exit();
		break;
		default: 
			System.err.println("!!Invalid selection. Select between 1 to 5");
		
		}
				
		
	}
	}
	
	private static void exit() {
		System.out.println("------Good Bye------");
		System.exit(0);
		
	}

	private static void printAllStudentData() {
		
		if(studentList.size()>0) {
		System.out.println("------Print all students data------");
		for(student ss : studentList) {
			ss.printStudentInfo();
		}
		}else {
			System.out.println("------No students data------");	
		}
	}

	private static void findStudentById(java.util.Scanner scanner2) {
		// TODO Auto-generated method stub
		
	}

	private static void enrollStudent(Scanner scanner2) {
		System.out.println("Enter the student name");
		String name = Scanner.next();
		System.out.println("The name is : "+name);
		
		System.out.println("Enter the student age");
		int age = Scanner.nextInt();
		System.out.println("The age is : "+age);
		
		System.out.println("Enter the student ID");
		String studentId = Scanner.next();
		System.out.println("The id is : "+studentId);
		
		student newstudent = new student(name, age, studentId);
		studentList.add(newstudent);
		
		while(true) {
		System.out.println("Enter the course to be enrolled!! stop when done");
		String courseName = Scanner.next();
		if(courseName.equalsIgnoreCase("done")) {
			break;
		}
		newstudent.enrollCourse(courseName);
		}
		newstudent.printStudentInfo();
	}

	public static student findStudentById(String studentId) {
		
		student result = null;
		try {
		result = studentList.stream().filter(x -> x.getStudentId().equalsIgnoreCase(studentId)).
		findFirst().orElseThrow(()-> new RuntimeException("!!No data found"));
		}
		catch(RuntimeException e) {
			System.err.println("The student is "+studentId+" which is not valid");
		}
		return result;
	}
	
	private static void sortByName() {
		
//		Comparator<student> studentComparatorName = (o1,o2) ->o1.getName().compareTo(o2.getName());
				
		
		Comparator<student> studentComparatorName = new Comparator<student>() {
			@Override
			public int compare(student o1, student o2) {			
				return o1.getName().compareTo(o2.getName());
			}		
		};	
		Collections.sort(studentList,studentComparatorName);
		System.out.println(studentList);
	}

}
