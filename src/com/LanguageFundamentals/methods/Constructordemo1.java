package com.LanguageFundamentals.methods;

//Whenever, A java Program does not contain, any constructors
//then, Java compiler creates a default constructor, which we cannot see.

public class Constructordemo1 {
	 int id;
	 String name;
	
// no-arg constructor
	Constructordemo1()
	{
		System.out.println("no arg constructor called");

	}
// parameterized constructor
	Constructordemo1(int id,String name)
	{
		System.out.println("parameterized constructor");
		  this.id=id;
		  this.name=name;
	}  
///	The below Object is created with the help of default constructor, when there is no any other constructors.
////	The below Object is created with the help of no-arg constructor, if the class contains no-argumented constructor.	
	public static void main(String[] args) {
		System.out.println("main method started");
		Constructordemo1 d=new Constructordemo1();
		    //  id=203;
		    //  name="niha";
		   d.studentInfo();
		      
  ///Whenever we want to assign the values, while creating an object then will use 
	///parameterized constructor.
	    Constructordemo1 d1=new Constructordemo1(100,"rahul");          
	           d1.studentInfo();	    
	}
	
	void studentInfo() {
		System.out.println("Student ID : " + id);
		System.out.println("Student Name  : " + name);
		System.out.println("********************************");

	}
}
