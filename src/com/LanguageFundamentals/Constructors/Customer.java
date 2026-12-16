package com.LanguageFundamentals.Constructors;
//constructor chaining
public class Customer {
	 int customerid;	
	 String cust_name;
	 int age;
	 long mobileno;
  Customer( int customerid, String cust_name, int age, long mobileno)
  {
	  System.out.println("four arg constructor called");
	  this.customerid=customerid;
	  this.cust_name=cust_name;
	  this.age=age;
	  this.mobileno=mobileno;	  
 
  }
  Customer(int customerid,String cust_name, int age)
  {
	  System.out.println("three arg constructor called");
	  this(500,"percy",34,9848196456L);
	  
  }
  Customer(int customerid,String cust_name)
  {
	  System.out.println("two arg constructor called");
	  this(500,"percy",34);
	  
  }
  Customer(int customerid)
  {
	  System.out.println("one arg constructor called");
	  this(500,"percy");
  }
  Customer()
  {
	  System.out.println("no arg constructor called");
	  this(500);
  }

	public static void main(String[] args) {
		 Customer c=new Customer();
           c.display();
         // Customer c1=new Customer(300,"siri");
         // c1.display();
           
	}
    void display()
    {
  	  System.out.println("customer id:"+customerid);
	  System.out.println("customer name:"+cust_name);
	  System.out.println("customer age:"+age);	
	  System.out.println("customer mobileno:"+mobileno);


    }
}
