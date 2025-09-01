package edu.jspider.lamda1;

public class MainThread {
	public static void main(String[] args) {
		
//		MyClass class1=new MyClass();
//		
//		Thread thread=new Thread(class1);
//		thread.run();
		
		Runnable runnable=()->{
			for(int i=0;i<=10;i++) {
				System.out.println("BYE "+i);
			}
		};
		Thread thread=new Thread(runnable);
		thread.start();;
		
		Thread thread2=new Thread(()->{
			for(int i=0;i<=10;i++) {
				System.out.println("Hello "+i);
			}
		});
		
		thread2.start();;
		
		
	}
}
