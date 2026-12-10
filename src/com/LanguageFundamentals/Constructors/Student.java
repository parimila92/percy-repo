package com.LanguageFundamentals.Constructors;

public class Student {
	  int id;
	  String name;
	  int age;
	
     Student()
     {
    	   System.out.println("No arg constructor called");
    	    id=300;
    	    name="nirmala";
    	    age=23;
     }
     Student(int id,String name,int age)
     {
    	 System.out.println("two arg constructor called");
 	      this.id=id;
 	      this.name=name;
 	      this.age=age;
     }
		

	public static void main(String[] args) {
		  Student s=new Student();
		   s.stdinfo();
		  Student s1= new Student(100,"pandu",34);
		       s1.stdinfo();
				

	}
	void stdinfo()
	{
		System.out.println("student id number:"+id);
		System.out.println("student name:"+name);
		System.out.println("student name:"+age);

	}
	
}
