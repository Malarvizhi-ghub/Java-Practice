package Task;
public class SwapNumbers {
	public static void main(String[] args) {
	        int a = 10;
	        int b = 20;

	        System.out.println("Before Swapping Using Temp:");
	        System.out.println("a = " + a);
	        System.out.println("b = " + b);
	        int temp = a;
	        a = b;
	        b = temp;
	        System.out.println("After Swapping Using Temp:");
	        System.out.println("a = " + a);
	        System.out.println("b = " + b);

	        a = 10;
	        b = 20;
	        System.out.println("\nBefore Swapping (Without Temp):");
	        System.out.println("a = " + a);
	        System.out.println("b = " + b);
	        a = a + b;
	        b = a - b;
	        a = a - b;
	        System.out.println("After Swapping (Without Temp):");
	        System.out.println("a = " + a);
	        System.out.println("b = " + b);
	    }
	}

