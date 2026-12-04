package com.LanguageFundamentals.methods;

public class TestMethodstask1 {

	public static void main(String[] args) {
		
		 long Bankbalance= 5000000000L;
		 int Mobile_price= 15000;
		 float GST= 18.5f;
		 double discount=12.5;
		 
		 double GST1= (Mobile_price*GST)/100;
		 double Discountamount= (Mobile_price*discount)/100;
		double Final_price= Mobile_price-Discountamount+GST1;
		 double final_balance= Bankbalance-Final_price;
		 
		System.out.println("Bank balance is:"+ Bankbalance);
		System.out.println("GST amount is:"+ GST1);
	    System.out.println("Discountamount is:"+Discountamount);
	    System.out.println("final amount is:"+Final_price);
	    System.out.println("final balance is:"+final_balance);
	    
	}

}
