package edu.jspiders.labda2;

import java.util.Map;
import java.util.TreeMap;

public class Main2 {

	public static void main(String[] args) {
		Map<Integer,String> map=new TreeMap<>();
		map.put(1, "a");
		map.put(3,"b");
		map.put(2, "c");
		System.out.println("Before manual Sorting:"+map);
		
		Map<Integer,String> map1=new TreeMap<>((a,b)->b-a);
		map1.put(1, "a");
		map1.put(3,"b");
		map1.put(2, "c");
		System.out.println("After manual sorting desc:"+map1);
		
	}
}
