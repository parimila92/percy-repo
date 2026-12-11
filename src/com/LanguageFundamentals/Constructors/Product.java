package com.LanguageFundamentals.Constructors;

public class Product {

	String model;
	String brand;
	double price;

	Product() {
		

	}
	public Product(String model, String brand, double price) {
		System.out.println("Parameterzied constructor called ");
		this.model = model;
		this.brand = brand;
		this.price = price;
	}

	public static void main(String[] args) {
		System.out.println("main method strated from product");

	}

	void mobileInfo() {
		System.out.println("Brand of the Mobile  : " + brand);
		System.out.println("Model of the Mobile  : " + model);
		System.out.println("Price of the Mobile  : " + price);
	}

}
class Mobile extends Product {

	public Mobile() 
	{
		super();

	}
	public static void main(String[] args) {
		System.out.println("main method strated from Mobile ");

		Mobile m1 = new Mobile();
		m1.mobileInfo();

		System.out.println("main method ended from Mobile ");
	}
	
// method override by child class, when we use same method, and when we call,child method will be called
	@Override
	void mobileInfo() {
		System.out.println("child");
		System.out.println("Brand of the Mobile  : " + brand);
		System.out.println("Model of the Mobile  : " + model);
		System.out.println("Price of the Mobile  : " + price);
	}

}



