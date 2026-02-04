package com.studentapp;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Student {

	private String name;
	private int age;
	private String studentId;
	private List<String> courses;

	public Student(String name, int age, String studentId) {
		super();
		if (validateAge(age) && validateName(name) && validateStudentId(studentId)) {
			this.name = name;
			this.age = age;
			this.studentId = studentId;
			courses = new ArrayList<String>(); // Initialization of course !!
		}
	}

	public void enrollCourse(String course) {
		if (validateCourseName(course)) {
			if (!courses.contains(course)) { // contains method is used to check is certain object is part of ArrayList
				courses.add(course); // arrayList is nonIdempotent in nature means it can have duplicate elements
				System.out.println("Student is enrolled to " + course + " successfully!!");
			} else {
				System.err.println("Student is already enrolled to the Course " + course);
			}
		}
	}

	public void pintStudentInfo() {
		System.out.println("=========== Student Inforamtion ===========");
		System.out.println("Student name: " + name);
		System.out.println("Student age: " + age);
		System.out.println("Student Id: " + studentId);
		System.out.println("Enrolled for " + courses);
	}

	@Override
	public String toString() {
		return "Student [name=" + name + ", age=" + age + ", studentId=" + studentId + ", courses=" + courses + "]";
	}

	// Validation Methods, if you have instance variable you should have validation
	// checks
	public boolean validateAge(int age) {
		if (age >= 19 && 35 >= age) {
			return true;
		} else {
			System.err.println("Invalid age!! Student age needs to be between 19 and 35");
			return false;
		}
	}

	public boolean validateName(String name) {
		// kajal
		String nameRegx = "^[a-zA-Z\\s]+$";
		Pattern namePattern = Pattern.compile(nameRegx);
		Matcher nameMatcher = namePattern.matcher(name);
		if (nameMatcher.matches()) {
			return true;
		} else {
			System.err.println("Invalid Name!!! Please enter alphabets only");
			return false;
		}
	}

	private boolean validateStudentId(String studentId) {
		String studentIdRegex = "S-\\d+$"; // S-123
		Pattern pattern = Pattern.compile(studentIdRegex);
		Matcher matcher = pattern.matcher(studentId);
		if (matcher.matches()) {
			return true;
		} else {
			System.err.println("Invalid student ID... ex:S-123");
			return false;
		}
	}

	public boolean validateCourseName(String course) {
		if (course.equalsIgnoreCase("Java") || course.equalsIgnoreCase("DSA") || course.equalsIgnoreCase("DevOps")) {
			return true;
		} else {
			System.err.println("Invalid course name!! Please select courses from the list!! [Java, DSA, DevOps]");
			return false;
		}
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getStudentId() {
		return studentId;
	}

	public void setStudentId(String studentId) {
		this.studentId = studentId;
	}

	public List<String> getCourses() {
		return courses;
	}

	public void setCourses(List<String> courses) {
		this.courses = courses;
	}

}
