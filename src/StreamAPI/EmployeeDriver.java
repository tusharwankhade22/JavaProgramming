package StreamAPI;

import java.util.ArrayList;
import java.util.List;



public class EmployeeDriver {
	
	
	
	public static void main(String[] args) {
		 List<Empolyee> emp = generateSampleEmployees();
		 
		 emp.stream().filter(i->i.getCity().startsWith("B")).forEach(System.out::println);
		 
	}
	
	public static List<Empolyee> generateSampleEmployees() {
		
		List<Empolyee> employees=new ArrayList<Empolyee>();

        
        employees.add(new Empolyee(5, "Ethan", "Delhi", 40, "Male", "Admin", 2010, 75000));
        employees.add(new Empolyee(6, "Fiona", "Mumbai", 32, "Female", "HR", 2013, 57000));
        employees.add(new Empolyee(7, "George", "Chennai", 29, "Male", "Sales", 2019, 50000));
        employees.add(new Empolyee(1, "Alice", "Chennai", 28, "Female", "IT", 2018, 60000));
        employees.add(new Empolyee(2, "Bob", "Bangalore", 35, "Male", "HR", 2015, 55000));
        employees.add(new Empolyee(8, "Hannah", "Bangalore", 31, "Female", "IT", 2017, 68000));
        employees.add(new Empolyee(9, "Ian", "Pune", 34, "Male", "Finance", 2012, 72000));
        employees.add(new Empolyee(10, "Julia", "Hyderabad", 27, "Female", "IT", 2021, 61000));
        employees.add(new Empolyee(3, "Charlie", "Hyderabad", 30, "Male", "Finance", 2016, 58000));
        employees.add(new Empolyee(4, "Diana", "Pune", 26, "Female", "IT", 2020, 62000));
       
                
        return employees;
	}
}
