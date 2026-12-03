package javafirstcode;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;

public class Normalobjects {
	BigInteger b1;
	BigInteger b2;
	BigDecimal b3;
	BigDecimal b4;
 	public static void main(String[] args) {
		BigInteger b1 = new BigInteger("11556899937378");
		BigInteger b2 = new BigInteger("3637373883833763");
		BigDecimal b3=new BigDecimal(13373838.3537338383);
		BigDecimal b4=new BigDecimal(22673744.363733883);

		System.out.println(b1.add(b2));
		System.out.println(b1.subtract(b2));
		System.out.println(b1.multiply(b2));
		System.out.println(b2.divide(b1));
		
		System.out.println(b3.add(b4));
		System.out.println(b3.subtract(b4));
		System.out.println(b3.multiply(b4));
		System.out.println(b3.divide(b4,4,RoundingMode.HALF_UP));
		
		StringBuffer t1=new StringBuffer("hi");
		System.out.println(t1);
		StringBuilder t2=new StringBuilder("hello");
		System.out.println(t2);
	}
}
