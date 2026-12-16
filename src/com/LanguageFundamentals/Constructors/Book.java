package com.LanguageFundamentals.Constructors;

public class Book {
	  String title;
	  double price;
	  
	  Book(String title,double price)
	  {
		 this.title=title;
		 this.price=price;
	  }
	
public static void main(String[] args) {
    	  Book b= new Book("Life of man of god",30000.0);
		  b.display();
		  
	}
  void display()
  {
	  System.out.println("Book title is:"+title);
	  System.out.println("Book title is:"+price);
  }
}
