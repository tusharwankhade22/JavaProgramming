package edu.jspiders.labda2;

import java.util.Set;
import java.util.TreeSet;

public class Main1 {

	public static void main(String[] args) {
		
		Set<Integer> set=new TreeSet<>();
		set.add(22);
		set.add(1);
		set.add(13);
		System.out.println("Before manual sorting:"+set);
		
		Set<Integer> set1=new TreeSet<>((a,b)->b-a);
		set1.add(22);
		set1.add(1);
		set1.add(13);
		System.out.println("After manual sorting desc:"+set1);
	}
}
