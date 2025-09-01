package edu.jspiders.labda2;

public class Student {
	
	public Integer id;
	public String name;
	
	@Override
	public String toString() {
		return  this.id +":"+this.name ;
	}

	public Student(Integer id, String name) {
		super();
		this.id = id;
		this.name = name;
	}
	
	

}
