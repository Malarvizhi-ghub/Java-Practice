package Task;
import java.lang.Math;
public class MaxMin {
	    public static void main(String[] args) {
	       int i1 = 23;
	       int i2 = 67;
	       byte b1 = 2;
	       byte b2 = 8;
	       short s1 = 500;
	       short s2 = 309;
	       long l1 = 10500;
	       long l2 = 80900;
	       float f1 = 2.98f;
	       float f2 = 7.894f;
	       double d1 = 98000.00;
	       double d2 = 28000.00;
	       
	        System.out.println("Integer Min Value: " + Math.max(i1,i2));
	        System.out.println("Integer Max Value: " + Math.min(i1,i2));
	        System.out.println("Byte Min Value: " + Math.max(b1,b2));
	        System.out.println("Byte Max Value: " + Math.min(b1,b2));
	        System.out.println("Short Min Value: " + Math.max(s1,s2));
	        System.out.println("Short Max Value: " + Math.min(s1,s2));
	        System.out.println("Long Min Value: " +Math.max(l1,l2));
	        System.out.println("Long Max Value: " +Math.min(l1,l2));
	        System.out.println("Float Min Value: " + Math.max(f1,f2));
	        System.out.println("Float Max Value: " + Math.min(f1,f2));
	        System.out.println("Double Min Value: " +Math.max(d1, d2) );
	        System.out.println("Double Max Value: " + Math.min(d1, d2));
	    }
	}

