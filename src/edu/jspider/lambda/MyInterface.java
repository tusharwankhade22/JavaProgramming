package edu.jspider.lambda;

@FunctionalInterface
public interface MyInterface {
	
	public void sayHello(); //abstract method
	
	default void sayBye() {     //default method
		System.out.println("BYE");
	}
	
	public static void sayOk() {      //static method
		System.out.println("OKay");
	}
}
