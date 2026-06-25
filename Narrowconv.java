package Task;
public class Narrowconv {
    public static void main(String args[]) {
    	int i = 250;
    	double d = 25400.08;
    	long l = 3408976;
    	byte b = (byte)i;
    	float f = (float)d;
    	int i1 = (int)l;
    	
     System.out.println(((Object)b).getClass().getSimpleName()+""+b);
   	 System.out.println(((Object)f).getClass().getSimpleName()+""+f);
   	 System.out.println(((Object)i1).getClass().getSimpleName()+""+i1);
    }
}
