package Project.org;

import java.util.Scanner;

public class ATM_project {
	
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
	
		System.out.println("Welcome TO Our Bank");
		
		double deposit;
		int atm_Pin = 1234;
		long bankbal =10000l;
		double withdraw;
		
		System.out.println("Enter your pin:");
		int pin = sc.nextInt();
		
		if(atm_Pin == pin) {
		
		System.out.println("****WELCOME****");
		
		
			System.out.println("1.Balance Enquiry");
			System.out.println("2.Withdraw Cash");
			System.out.println("3.Deposit Amount");
			System.out.println("4.generate New pin");
		
		String option;
		System.out.println("Enter your option");
		option = sc.next();
		switch(option)  {
	
		  case "1" : {
			  System.out.println("Bankbal: "+bankbal); break;
		  }
		  case "2" : {
			  System.out.println("Enter Withdraw the Amount");
			  withdraw = sc.nextInt();
			  if(bankbal >= withdraw) {
				  bankbal -= withdraw;
				  System.out.println("your bankbalance: "+bankbal);
				  
			  }
			  else {
				  System.out.println("NO Balance");
			  }
			 
			  break;
		  }
		  
		  case "3" : {
			  System.out.println("Enter your deposit Amount");
			  deposit = sc.nextInt();
			  bankbal += deposit;
			  System.out.println("your BankBalance: "+ bankbal);
			  break;
		  }
		  
		  case "4" : {
			  System.out.println("Enter your old pin");
			  int oldpin = sc.nextInt();
			  if(atm_Pin == oldpin) {
				  System.out.println("Enter new ");
				  atm_Pin = sc.nextInt();
			  }
			  
		  }
		  
		  
		
		}
		
		
	}
	else {
		System.out.println("your pin is incorrect! Access Denied");
		System.out.println("Try Again");
	}
	}
}
