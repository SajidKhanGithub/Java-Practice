package com.nt.test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.DoubleSummaryStatistics;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class StudentTest {

	public static void main(String[] args) {
		List<Student> studentList = new ArrayList<Student>();

		studentList.add(new Student("Paul", 11, "Economics", 78.9));
		studentList.add(new Student("Zevin", 12, "Computer Science", 91.2));
		studentList.add(new Student("Harish", 13, "History", 83.7));
		studentList.add(new Student("Xiano", 14, "Literature", 71.5));
		studentList.add(new Student("Soumya", 15, "Economics", 77.5));
		studentList.add(new Student("Asif", 16, "Mathematics", 89.4));
		studentList.add(new Student("Nihira", 17, "Computer Science", 84.6));
		studentList.add(new Student("Mitshu", 18, "History", 73.5));
		studentList.add(new Student("Vijay", 19, "Mathematics", 92.8));
		studentList.add(new Student("Harry", 20, "History", 71.9));

		// Collecting top 3 performing students into List
		List<Student> top3Students = studentList.stream()
				.sorted(Comparator.comparingDouble(Student::getPercentage).reversed()).limit(3)
				.collect(Collectors.toList());
		System.out.println("Top 3 students are: ");
		System.out.println(top3Students);
		System.out.println();

		// Collecting subjects
		Set<String> subjects = studentList.stream().map(Student::getSubject).collect(Collectors.toSet());
		System.out.println("Subjects are:");
		System.out.println(subjects);
		System.out.println();

		// Collecting name and percentage of each student
		Map<String, Double> namePercentageMap = studentList.stream()
				.collect(Collectors.toMap(Student::getName, Student::getPercentage));
		System.out.println(namePercentageMap);
		System.out.println();

		// Collecting first 3 students into LinkedList
		LinkedList<Student> studentLinkedList = studentList.stream().limit(3)
				.collect(Collectors.toCollection(LinkedList::new));
		System.out.println(studentLinkedList);
		System.out.println();

		/*
		 * This method returns a Collector which concatenates input elements separated
		 * by the specified delimiter. Collecting the names of all students joined as a
		 * string & separated by ,
		 */
		String namesJoined = studentList.stream().map(Student::getName).collect(Collectors.joining(", "));
		System.out.println(namesJoined);
		System.out.println();

		// Counting number of students
		Long studentsCount = studentList.stream().collect(Collectors.counting());
		System.out.println("Number of students: " + studentsCount);
		System.out.println();

		// Collecting average percentage
		Double avgPercentage = studentList.stream().collect(Collectors.averagingDouble(Student::getPercentage));
		System.out.println("Average Percantage: " + avgPercentage);
		System.out.println();

		// Extracting highest, lowest and average of percentage of students
		DoubleSummaryStatistics studentStats = studentList.stream()
				.collect(Collectors.summarizingDouble(Student::getPercentage));
		System.out.println("Highest Percentage: " + studentStats.getMax());
		System.out.println("Lowest Percentage : " + studentStats.getMin());
		System.out.println("Average Percentage: " + studentStats.getAverage());
		System.out.println();

		// This method groups the input elements according supplied classifier and
		// returns the results in a Map.
		// Grouping the students by subject
		Map<String, List<Student>> studGroupBySubject = studentList.stream()
				.collect(Collectors.groupingBy(Student::getSubject));
		System.out.println(studGroupBySubject);
		System.out.println();

		/*
		 * This method partitions the input elements according to supplied Predicate and
		 * returns a Map<Boolean, List<T>>. Under the true key, you will find elements
		 * which match given Predicate and under the false key, you will find the
		 * elements which doesn’t match given Predicate.
		 * 
		 * Partitioning the students who got above 80.0% from who don’t.
		 */
		Map<Boolean, List<Student>> studentspartionedByPercentage = studentList.stream()
				.collect(Collectors.partitioningBy(student -> student.getPercentage() > 80.0));
		System.out.println(studentspartionedByPercentage);
		System.out.println();
		
		//Collecting first 3 students into List and making it unmodifiable
		List<Student> first3Students = studentList.stream().limit(3)
				.collect(Collectors.collectingAndThen(Collectors.toList(), Collections::unmodifiableList));
        System.out.println(first3Students);
		
		

	}

}
