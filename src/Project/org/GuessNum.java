package Project.org;

import java.util.Random;
import java.util.Scanner;

public class GuessNum {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		Random rand = new Random();
		
		System.out.println("Enter the number 1 - 100");
		
		int guess_Number =rand.nextInt(100)+1;//0 to 99 +1
		
		int guess=0; // for the staring value
		
		//while (guess_Number != guess) {
		guess = sc.nextInt();
		
		if(guess >= guess_Number) {
			System.out.println("nummber is : "+guess_Number); 
			System.out.println("Your enter the highest number");
		}
		else if(guess <= guess_Number) {
			System.out.println("nummber is : "+guess_Number); 
			System.out.println("your enter low! try again");
		}
		
		else { 
			System.out.println("correct num");
		}
		}
			
		}
	


