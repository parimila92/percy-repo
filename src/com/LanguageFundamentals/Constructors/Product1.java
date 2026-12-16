package com.LanguageFundamentals.Constructors;

public class Product1 {
	
	String ProductName;
	Double price;
	
    Product1()
	{
	System.out.println("no arg constructor caled");
    }
    
	Product1(String ProductName,Double price)
	{
		this.ProductName=ProductName;
		this.price=price;
	}
	Product1(Product1 p)
	{
		this.ProductName=p.ProductName;
		this.price=p.price;
	}
	
	

	public static void main(String[] args) {
		Product1 p= new Product1("vivo",30000.0);
		 p.display();
		Product1 p1= new Product1(p);
		 p1.display();
		 Product1 p2=new Product1(p1);
						
		
	}
	void display()
	{
		System.out.println("ProductName:" +ProductName);
		System.out.println("Product price:" +price);		
	}
	

}
