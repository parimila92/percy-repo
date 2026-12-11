package com.LanguageFundamentals.Constructors;

public class Vehicle extends Object {
	String brand;
	String model;
	double price;

// Constructor cannot have more than one explicit constructor call
   public Vehicle(String brand, String model, double price) {
		System.out.println("parameterized constructor called  from vehicle");
		super();
		this.brand = brand;
		this.model = model;
		this.price = price;
	}
 public Vehicle(String brand, String model) {
	System.out.println("two arg constructor called  from vehicle");
	 super();
	 }

	Vehicle() {
		 super() ; 
		System.out.println("no-arg constructor called from Vehicle !!");
	}

	public static void main(String[] args) {
		System.out.println("main method started from Vehicle !!");

		System.out.println("main method ended from Vehicle !!");
	}
}

//When we extends, every child constructor by default calls the super class no-arg constructor ..
class Scooty extends Vehicle {

   Scooty() {
	   // super();
	   super("Honda", "Activa",150000.00);
     	System.out.println("no-arg constructor called from Scooty ");
   }
   
	Scooty(String brand,String model) {
	  super("savuki","vasuki",30000.00);
		System.out.println("paramiterized constructor called from Scooty ");
	}

	public static void main(String[] args) {
		System.out.println("main method started from Scooty !!");

     	Scooty s1 = new Scooty();  // every child class will constructor will automatically calls the parent cls constructor by default	    
     	s1.scootyInfo();

		Scooty s=new Scooty("suzuki","v");
		s.scootyInfo();
		
	System.out.println("main method ended from Scooty !!");
	}

	void scootyInfo() {
		System.out.println("Brand of the Scooty : " + brand);
		System.out.println("Model of the Scooty : " + model);
		System.out.println("price of the Scooty : " + price);
	}

}
