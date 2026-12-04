package com.LanguageFundamentals.methods;

import java.util.Scanner;

public class BankAccount {
	   
	 double balance=10000.00;
	
	 void main(String[] args) {
		
		System.out.println("main method started:");
		 Scanner sc=new Scanner(System.in);
		 System.out.println("Enter your deposit amount:");
	     double damount=sc.nextDouble();
	     
	  // calling the method by passing the values
	     deposit(damount);
	     
	     System.out.println("Enter your withdraw amount:");
	     double wamount=sc.nextDouble();
	    // calling the method by passing the values
	     withDraw(wamount);
		 
	}
        void deposit(double damount)
        {  
        	    if(damount>0)
        	    {
        	    	 balance=balance+damount;
        	    	 System.out.println("deposited sucessfully");
        	    }
        	    else
        	    {
        	    	System.err.println("Entered Invalid amount");
        	    }
          	checkbal();
        }
	 	void withDraw(double wamount) 
	 	{
	 		if(wamount<balance)
	 		{
	 		balance =balance-wamount;
	 		System.out.println("amount withdraw sucesfully");
	 		}
	 		else
	 		{
	 		System.err.println("Insufficient balance to withdraw !! please re-try with less amount");
	 		}
	 		checkbal();
	 	}
	 	void checkbal()
	 	{
	 		System.out.println("the current balance is:"+balance);
	 	}
	 
}
