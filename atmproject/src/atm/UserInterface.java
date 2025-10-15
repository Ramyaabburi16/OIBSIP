package atm;

import java.util.Scanner;

public class UserInterface {
     
	private static int status;

	public static void main(String[] args) {
		AtmImplementation impl=new AtmImplementation();
		System.out.println("Welcome To ATM  ...");
		try (Scanner sc = new Scanner(System.in)) {
			
			int atmNo=123;
			int atmPin=789;
			System.out.println("Enter Your ATM Number");
			int userAtmNo=sc.nextInt();
			System.out.println("Enter Your ATM Pin");
			int userAtmPin=sc.nextInt();
			
			if((atmNo==userAtmNo) &&(atmPin==userAtmPin)){
				while(true)
				{
				System.out.println(" 1.ViewBalance\n 2.DepositAmount\n 3.WithdrawAmount \n 4.ViewMiniStatement\n 5.Exit");
				System.out.println("Enter Your Choice :");
				int choice=sc.nextInt();
				
				  if(choice==1)
				   {
					impl.viewBalance();
				  }
				  else if (choice==2)
				  {
					System.out.println("Enter the Amount to Deposit");
					double depositAmount=sc.nextDouble();
					impl.depositAmount(depositAmount);
				 }
				  else if(choice==3)
				  { 
					System.out.println("Enter the Amount to Withdraw");
					double withDrawAmount=sc.nextDouble();
					impl.withDrawAmount(withDrawAmount);
				  }
				  else if(choice==4)
				  {
					impl.viewMiniStatement();
					
				   }
				  else if(choice==5)
				  {
					System.out.println(" Collect Your ATM Card\n Thank You For Visiting ...");
					System.exit(status);
					
				  }
			  }
			}	
				
			
			   
			else {
				System.out.println("INCORRECT AIMPIN OR ATMNO");
			}
		}
		
		

	}

}
