package com.LanguageFundamentals.Constructors;
//constructor chaining
public class Customer1 {
	 int customerid;	
	 String cust_name;
	 int age;
	 long mobileno;
  Customer1( int customerid, String cust_name, int age, long mobileno)
  {
	  System.out.println("four arg constructor called");
	  this.customerid=customerid;
	  this.cust_name=cust_name;
	   this.age=age;
	  this.mobileno=mobileno;	  
 
  }
  Customer1(int customerid,String cust_name, int age)
  {
	  this(customerid,cust_name,age,9848196456L);
	  System.out.println("three arg constructor called");	  
  }
  Customer1(int customerid,String cust_name)
  {
	  this(customerid,cust_name,34);
	  System.out.println("two arg constructor called");	  
  }
  Customer1(int customerid)
  {
	  this(customerid,"percy");
	  System.out.println("one arg constructor called");
  }
  Customer1()
  {
	  this(500);// this of or this method : to call current class constructor
//		this();//Recursive constructor invocation Customer()
	  System.out.println("no arg constructor called");
  }

	public static void main(String[] args) {
		 Customer1 c=new Customer1();
         c.display();
      //   Customer c1=new Customer(300,"siri");
      //   c1.display();
           
	}
    void display()
    {
  	  System.out.println("customer id:"+customerid);
	  System.out.println("customer name:"+cust_name);
	  System.out.println("customer age:"+age);	
	  System.out.println("customer mobileno:"+mobileno);


    }
}
