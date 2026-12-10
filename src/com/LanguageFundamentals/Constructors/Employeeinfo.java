package com.LanguageFundamentals.Constructors;

public class Employeeinfo {
	
	String empname;
	double esalary;
	static String CompName="infosys";
	int eage;
	
	Employeeinfo(String empname,double esalary)
	{
		System.out.println("two arg constructor called");
		  this.empname=empname;
		   this.esalary=esalary;
		  // CompName=CompName;	
		 
	}
	Employeeinfo(String empname,double esalary,int eage)
	{
		System.out.println("three arg constructor called");
		  this.empname=empname;
		  this.esalary=esalary;
		  this.eage=eage;	
		 
	}
	Employeeinfo()
	{
     	 System.out.println("no arg constructor called");
   }
	
 void main(String[] args) {
	System.out.println("main method called");
	  Employeeinfo e= new Employeeinfo();
	    e.empinfo();   
	//  Employeeinfo e1= new Employeeinfo("parimila",20000.0);
	//    e1.empinfo();
	  Employeeinfo e2= new Employeeinfo("siri",30000.0);
	       e2.empinfo();
	 // Employeeinfo e3= new Employeeinfo("rachana",70000.0,25);
	  //  e3.empinfo();
	}
      void empinfo()
      {
    		System.out.println("Employee name is:"+empname);
    		System.out.println("Employee salary is:"+esalary);
    		System.out.println("Employee comapny name is:"+CompName);
    		System.out.println("Employee age is:"+eage);

    		System.out.println("***********************************");

      }

}
