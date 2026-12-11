package com.LanguageFundamentals.Constructors;

public class Car1 {

	String model;
	String brand;
	int year;

	Car1(String model, String brand, int year)
	{
		this.model = model;
		this.brand = brand;
		this.year = year;
	}

	Car1(String model, String brand) {
		System.out.println("two arg costructor called");
		this("viska", "suziki", 2026);
		}

	Car1() 
	{
		 this("viska","suziki");
		System.out.println("no arg constructor called");
	
	
	}

	public static void main(String[] args) {

		Car1 c = new Car1();
		c.display();

	}
	void display() {
		System.out.println("model name:" + model);
		System.out.println("brand name:" + brand);
		System.out.println("year :" + year);

	}	

}
