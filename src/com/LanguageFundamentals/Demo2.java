package com.LanguageFundamentals;

public class Demo2 {

	public static void main(String[] args) {
	    int PriceofPencil=7;
	    int UserAmount=100;
	    
  // System.out.println(UserAmount-PriceofPencil); // substraction
  //  System.out.println(UserAmount+PriceofPencil); // addition
  //  System.out.println(UserAmount*PriceofPencil); // multiply    
  System.out.println("pencils user can purchase:" +UserAmount/PriceofPencil); // gives quotient 
  System.out.println("balance amount is:" + UserAmount%PriceofPencil); // gives reminder value
  
	}

}
