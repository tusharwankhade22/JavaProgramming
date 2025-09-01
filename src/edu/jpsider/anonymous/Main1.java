package edu.jpsider.anonymous;

public class Main1 {
	
	
	private void dosomething() {
		
		Employee1 employee1=()->{
			int a=4;
			System.out.println(a);
			return 100;
		};
		
		Employee1 employee2=new Employee1() {
			int a=4;
			@Override
			public int getSalary() {
				System.out.println(this.a);
				return 120;
			}
		};
	}
}
