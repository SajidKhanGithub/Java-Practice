package in.sajid.test;

//Scenario 1:
//Employee Management System
//We have a list of employees with (name, age, salary). Your task is to write a program to find the average salary of employees older 
//than 30 using Java 8.

public class Employee {
	private String name;
    private int age;
    private double salary;
    
    Employee(String name,int age,double salary){
        this.name = name;
        this.age = age;
        this.salary=salary;
    }
    public void setName(String name){
        this.name = name;
    }
    public String getName(){
        return name;
    }
    public void setAge(int age){
        this.age = age;
    }
    public int getAge(){
        return age;
    }
    public void setSalary(double salary){
        this.salary = salary;
    }
    public double getSalary(){
        return salary;
    }

}
