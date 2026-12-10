package com.LanguageFundamentals.methods;

//Q) Already, we have a default constructor then why we need have to create no arg constructor..?  
public class Constructordemo2 {
	 int eid;
	String ename;
     double esal;
     int eage;

 ///	Ans 1: Instead of JVM providing the default values, as a developer, 
 ///we want to assign the values for our data we can go for no-arg constructor.
 ///	Ans 2: Whenever we have a parameterized constructor, Java Compiler will not create a default constructor,
 ///But, We want to create a normal object without passing any values, we must need to have a no-arg constructor.  
 ///otherwise we will get a compile time error. 
    
// no-arg constructor
	Constructordemo2() {
		System.out.println("no arg constructor called");
		 eid = 100;
		 ename = "unknown";
		esal = 10000.00;
		eage = 21;
	}

	
// parameterized constructor
	Constructordemo2(int eid, String ename, double esal, int eage) {
		System.out.println("parameterized constructor");
		this.eid= eid;
		this.ename = ename;
		this.esal=esal;
		this.eage=eage;
	}

	public static void main(String[] args) {
		System.out.println("main method started");
		Constructordemo2 d = new Constructordemo2();
		//d.eid = 202;
		//d.ename = "percy";
		//d.esal=10000.0;
		//d.eage=23;
		//d.studentInfo();
		Constructordemo2 d1 = new Constructordemo2(100, "rahul",50000.0,28);
		d1.studentInfo();
	}

	void studentInfo() {
		System.out.println("Student ID : " + eid);
		System.out.println("Student Name  : " + ename);
		System.out.println("Student Name  : " + esal);
		System.out.println("Student Name  : " + eage);
		System.out.println("********************************");

	}
}
