package com.studentapp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Main2 {

	public static List<student> studentList;
	
	public static void main(String[] args) {
		
		System.out.println("**********Student Management **********");
		studentList = new ArrayList<student>();
		
		
		student s1;
		
		s1 = new student("gokul",34,"G-12");
		s1.enrollCourse("Java");
		s1.enrollCourse("Java123");
		s1.enrollCourse("python");
		
		student s2 = new student("Bhos",27,"G-15");
		s2.enrollCourse("python");
		s2.enrollCourse("selenium");
		
		student s3 = new student("Devs",28,"G-19");
		s3.enrollCourse("python");
		s3.enrollCourse("selenium");
	
		studentList.add(s1);
		studentList.add(s2);
		studentList.add(s3);
		
		student result = findStudentById("G-199");
		System.out.println("Result " + result);
		sortByName();
		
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
