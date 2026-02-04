package com.studentapp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Main {

	private static List<Student> studentList;
	private static Scanner scanner;

	public static void main(String[] args) {
		System.out.println("****** Student Managment System ******");
		studentList = new ArrayList<Student>();
		while (true) {
			System.out.println("*************** Welcome **************");

			scanner = new Scanner(System.in);
			System.out.println("Select an Option.... \n 1. Register a student \n 2. Find Student with studentId \n "
					+ "3. List All student Information \n 4. List Student Information in Sorted Order \n 5. Exit");

			int option = scanner.nextInt();

			switch (option) {
			case 1:
				enrollStudent(scanner);
				break;
			case 2:
				findStudentById(scanner);
				break;
			case 3:
				printAllStudentData();
				break;
			case 4:
				sortByName();
				break;
			case 5:
				exit();
				break;
			default:
				System.out.println("Invalid option selected!..\nEnter between 1 to 5");
				break;
			}
		}
	}

	private static void exit() {
		System.exit(0);

	}

	private static void sortByName() {
		Comparator<Student> studentNameComparator = (o1,o2) -> o1.getName().compareTo(o2.getName());
		Collections.sort(studentList, studentNameComparator);
		System.out.println(studentList);
	}

	private static void printAllStudentData() {

		if (studentList.size() > 0) {
			System.out.println("------- Print all Student data --------");
			for (Student student : studentList) {
				student.pintStudentInfo();
			}
			System.out.println("-------------------------------------");
		} else {
			System.err.println("Student List is Empty!! No student record found");
		}
	}

	private static void findStudentById(Scanner scanner2) {
		Student studentFound = null; 
		System.out.print("Enter the studentId: ");
		String studentId = scanner2.next();

		try {
			studentFound = studentList.stream().filter(student -> student.getStudentId().equalsIgnoreCase(studentId))
					.findFirst().orElseThrow(() -> new RuntimeException("No Data found !!"));
		} catch (RuntimeException e) {
			System.err.println("Student with id " + studentId + " not found..!!");
		}
		studentFound.pintStudentInfo();
	}

	private static void enrollStudent(Scanner scanner2) {
		System.out.println("***** Welcome to student enrollment please fill out details *****");

		System.out.print("Enter the Student Name: ");
		String studentName = scanner2.next();

		System.out.print("Enter the Student age: ");
		int studentAge = scanner2.nextInt();

		System.out.print("Enter the Student Id: ");
		String studentId = scanner2.next();

		Student newStudent = new Student(studentName, studentAge, studentId);

		studentList.add(newStudent);

		while (true) {
			System.out.println("Enter the course to be enrolled!!...Type Done to exit");
			String courseName = scanner2.next();
			if (courseName.equalsIgnoreCase("done")) {
				break; // exit from the loop you will use the break key word
			}
			newStudent.enrollCourse(courseName);
		}
		newStudent.pintStudentInfo();
	}

}
