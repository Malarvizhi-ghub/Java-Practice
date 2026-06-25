package Task;
import java.util.Scanner;
public class Employee {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Basic Salary: ");
		double basicSalary = sc.nextDouble();
		double hra = basicSalary * 0.20;   
		double da = basicSalary * 0.10;
		double tax = basicSalary * 0.05;
		double grossSalary = basicSalary + hra + da;
		double netSalary = grossSalary - tax;
		
		System.out.println("\n------ Salary Slip ------");
		System.out.println("Basic Salary : " + basicSalary);
		System.out.println("HRA (20%)    : " + hra);
		System.out.println("DA (10%)     : " + da);
        System.out.println("Tax (5%)     : " + tax);
        System.out.println("Gross Salary : " + grossSalary);
        System.out.println("Net Salary   : " + netSalary);
        sc.close();      
	    }
	}

