package Project.org;

import java.util.Scanner;

public class Calculator {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the first number");
		int a = sc.nextInt();
		
		System.out.println("Enter the second number");
		int b= sc.nextInt();
		
		System.out.println("Enter the which operartion do (+,-,*,/,sqra and sqrb");
		String op =sc.next();
		int result = 0;
		
		switch(op) {
		case "+" : result = a+b ; break;
		case "-" : result = a-b; break;
		case "*" : result = a*b ; break;
		case "/" : result = a/b ; break;
		case "sqra" : System.out.println(Math.sqrt(a));break;
		case "sqrb" : System.out.println(Math.sqrt(b));break;
		case "" : System.out.println(Math.incrementExact(a));break;
		default : System.out.println("enter valid details");
		
		
		}
		System.out.println("result :"+result);
	}

}
