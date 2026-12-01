package com.LanguageFundamentals;

import java.math.BigInteger;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class Datatypes5 {

	public static void main(String[] args) {
		 BigInteger bi1= new BigInteger("14759924738995699937283642455");
		 BigInteger bi2= new BigInteger("14759924738995699937283667892");
		 BigDecimal bd1=new BigDecimal("1393284386678.368881648765462539569903461966");
		 BigDecimal bd2=new BigDecimal("1393284386684.368881646365912782466431474364");

		 System.out.println(bi1.add(bi2));
		 System.out.println(bi1.multiply(bi2));
		 System.out.println( bi1.divide(bi2));
		 System.out.println(bi2.subtract(bi1));
		 System.out.println();
		 System.out.println(bd1.add(bd2));
		 System.out.println(bd1.multiply(bd2));
		 System.out.println(bd2.subtract(bd1));
		 System.out.println(bd2.divide(bd1,15,RoundingMode.HALF_UP)); 
		 // arithmetic exception due to the continution of decimal places..
         //so we should use roundingmode function with (decimal position,RoundingMode.HALF_UP)
		 //java automatically cannot terminate the decimal values.
		 
	}
}
