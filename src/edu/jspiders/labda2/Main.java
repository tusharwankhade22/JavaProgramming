package edu.jspiders.labda2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
	public static void main(String[] args) {
		
		List<Integer> list=new ArrayList<Integer>();
		list.add(10);
		list.add(60);
		list.add(30);
		list.add(80);
		list.add(20);
		list.add(90);	
		
		System.out.println(list);
		Collections.sort(list);
		System.out.println(list);
		
		//without using lambda expression
		Collections.sort(list,new myClass());
		System.out.println(list);
		
		//with using lambda expression
		Collections.sort(list,(a,b)->b-a);
		System.out.println(list);
		
		
	}
}
