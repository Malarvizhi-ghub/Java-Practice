package Task;
public class Typeconversion {
 public static void main(String args[]) {
	 short s = 100;
	 int i = 987;
	 float f = 5.871f;
	 
	 int a = s;
	 long b = i;
	 double c = f;
	 System.out.println(((Object)a).getClass().getSimpleName()+""+a);
	 System.out.println(((Object)b).getClass().getSimpleName()+""+b);
	 System.out.println(((Object)c).getClass().getSimpleName()+""+c);
 }
}
