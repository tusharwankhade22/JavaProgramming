package edu.jspiders.labda2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main3 {
	
	public static void main(String[] args) {
		Student s1=new Student(2, "Tushar");
		Student s2=new Student(3, "Gaytri");
		Student s3=new Student(4, "Gaurav");
		Student s4=new Student(1, "Ruturaj");
		
		
		List<Student> li=new ArrayList<Student>();
		li.add(s1);
		li.add(s2);
		li.add(s3);
		li.add(s4);
		
		Collections.sort(li,(a,b)->a.id - b.id);
		System.out.println(li);
		Collections.sort(li,(a,b)->b.id - a.id);
		System.out.println(li);
	}
}
