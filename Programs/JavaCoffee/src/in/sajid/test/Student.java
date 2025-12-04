package in.sajid.test;
/*Student Grades System
There is a list of students with their (name, grades). We have to find the name of the student who has the highest grade.*/
public class Student {
	private String name;
    private double grades;
    public Student(String name, double grades) {
        this.name = name;
        this.grades = grades;
    }
    public String getName() {
        return name;
    }
    public double getGrades() {
        return grades;
    }
}
