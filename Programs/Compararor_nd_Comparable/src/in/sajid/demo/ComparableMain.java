package in.sajid.demo;

import java.util.ArrayList;
import java.util.Collections;

public class ComparableMain {

	public static void main(String[] args) {
		 ArrayList<Student> al=new ArrayList<Student>();  
	        al.add(new Student(101,"Ryan Frey",23));  
	        al.add(new Student(106,"Kenna Bean",27));  
	        al.add(new Student(105,"Jontavius Herrell",21));  

	        Collections.sort(al);  
	        for(Student st:al){  
	            System.out.println(st.rollno+" "+st.name+" "+st.age);  
	        }  

	}

}
