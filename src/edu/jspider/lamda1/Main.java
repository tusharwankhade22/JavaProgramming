package edu.jspider.lamda1;

public class Main {
	public static void main(String[] args) {
//		Employee employee =new SoftwareDeveloper();
//		System.out.println(employee.getName()); 
		
		Employee employee= ()->{
			return "Software Engineer/Developer";
		};
		System.out.println(employee.getName());
		
		Employee editor=()->"Editor";
		System.out.println(editor.getName());
	} 
}
