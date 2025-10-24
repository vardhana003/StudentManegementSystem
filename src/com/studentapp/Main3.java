package com.studentapp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Main3 {
	private static List<Student> studentList;

	public static void main(String[] args) {
		System.out.println("***************** Student Management System *****************");
		System.out.println("************** Welcome ***************");
		studentList = new ArrayList<Student>();

		Student s1 = new Student("Arvindh", 22, "S-001");
		s1.enrollCourse("Java");
		s1.enrollCourse("DSA");
		s1.enrollCourse("DevOps");

		Student s2 = new Student("Bharath", 22, "S-002");
		s2.enrollCourse("DSA");

		Student s3 = new Student("Chethan", 23, "S-003");
		s3.enrollCourse("DevOps");

		studentList.add(s1);
		studentList.add(s2);
		studentList.add(s3);

		System.out.println();
		System.out.println("Searching student details by StudentId");
		Student result = findStudentById("S-001");
		System.out.println("Result" + result);
		sortByName();
	}

	private static void sortByName() {
		// Comparator for the student using Lambda expression
		Comparator<Student> studentNameComparator = (o1, o2) -> o1.getName().compareTo(o2.getName());

		// Boiler plate code for the Student Comparator
		// Comparator<Student> studentNameComparator = new Comparator<Student>() {
//
//			@Override
//			public int compare(Student o1, Student o2) {
//				return o1.getName().compareTo(o2.getName());
//			}
//
//		};

		Collections.sort(studentList, studentNameComparator);
		System.out.println(studentList);
	}

	public static Student findStudentById(String studentId) {
		Student result = null;

		try {
			result = studentList.stream().filter(x -> x.getStudentId().equalsIgnoreCase(studentId)).findFirst()
					.orElseThrow(() -> new RuntimeException("No Data found!!!"));

		} catch (RuntimeException e) {
			System.err.println("Student with ID " + studentId + " not found");
		}
		return result;
	}
}
