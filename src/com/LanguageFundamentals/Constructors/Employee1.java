package com.LanguageFundamentals.Constructors;

public class Employee1 {

		int emp_id;
		 String emp_name;
		 double sal;
		 static int c=1;
		
		 
		 Employee1(String emp_name,double sal)
		 {    
			 this.emp_id=c++;
			 this.emp_name=emp_name;
			 this.sal=sal;
		 }
		 Employee1(Employee1 e,String emp_name)
		 {
			 emp_id=e.emp_id;
			 this.emp_name=emp_name;
			 sal=e.sal; 
		 }
		public static void main(String[] args) {
			Employee1 e= new Employee1("percy",20000.00);
			e.disp();
			Employee1 e1= new Employee1(e,"rahul");
			e1.disp();
			Employee1 e2= new Employee1("asha",1000.0);
			e2.disp();
			Employee1 e3= new Employee1(e2,"raju");
			e3.disp();
			Employee1 e4= new Employee1("siri",1000.0);
			e4.disp();
			Employee1 e5= new Employee1(e4,"sahan");
			e5.disp();
			

		}
		void disp() {
			System.out.println("employee id:"+emp_id);
			System.out.println("employee name:"+emp_name);
			System.out.println("employee salary:"+ sal);
		}


	}

