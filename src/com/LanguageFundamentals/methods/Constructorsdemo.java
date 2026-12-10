package com.LanguageFundamentals.methods;

public class Constructorsdemo {
	int id;
	String name;
	// no-arg constructor jvm uses this constructor, when my main method is instance,
	//if i am having a constructor in my class then jvm didnot provide default constructor
	Constructorsdemo()
	{
		System.out.println("no arg constructor called");
         id=200;
         name="sneha";
	}
	
	
	public static void main(String[] args) {
		System.out.println("main method started");
		Constructorsdemo d=new Constructorsdemo();
		      d.studentInfo();
		      
	}
	
	void studentInfo() {
		System.out.println("Student ID : " + id);
		System.out.println("Student Name  : " + name);
		System.out.println("********************************");

	}
}
