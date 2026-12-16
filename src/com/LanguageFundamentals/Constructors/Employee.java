package com.LanguageFundamentals.Constructors;

public class Employee {
	
	 int emp_id;
	 String emp_name;
	 double sal;
	 static int c=1;
	
	 
	 Employee(String emp_name,double sal)
	 {    
		 this.emp_id=c++;
		 this.emp_name=emp_name;
		 this.sal=sal;
	 }
	 Employee(Employee e)
	 {
		 emp_id=e.emp_id;
		 emp_name=e.emp_name;
		 sal=e.sal; 
	 }
	public static void main(String[] args) {
		Employee e= new Employee("percy",20000.00);
		e.disp();
		Employee e1= new Employee(e);
		e1.disp();
		Employee e2= new Employee("asha",1000.0);
		e2.disp();
		Employee e3= new Employee(e2);
		e3.disp();
		Employee e4= new Employee("siri",1000.0);
		e4.disp();
		Employee e5= new Employee(e4);
		e5.disp();
		

	}
	void disp() {
		System.out.println("employee id:"+emp_id);
		System.out.println("employee name:"+emp_name);
		System.out.println("employee salary:"+ sal);
	}

}
