package edu.jspider.lambda;

public interface A{

	default void sayHello() {             //default method in interface
		System.out.println("Hello Everyone");
	}
	
	public static void sayMsg() {
		System.out.println("How are you!");
	}
	
	public void sayBye();
	
	public static void main(String[] args) {
		System.out.println("Hello Everyone!");
		A.sayMsg();
	
	}
}
