package edu.jpsider.anonymous;

public class Main {
	public static void main(String[] args) {
		
		Employee employee=new Employee() {
			
			@Override
			public int getSal() {
				
				return 40000;
			}
			
			@Override
			public String getDesignation() {
				// TODO Auto-generated method stub
				return "Software Engineer";
			}
		};
		
		System.out.println(employee.getDesignation());
		System.out.println(employee.getSal());
	}

}
