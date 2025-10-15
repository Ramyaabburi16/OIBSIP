package atm;

import java.util.HashMap;
import java.util.Map;

public class AtmImplementation implements AtmInterface {
	
	Atm atm=new Atm();
	Map<Double,String> miniStmt=new HashMap<>();
	
	//View Balance
	public void viewBalance() {
		System.out.println("Available Balance : "+atm.getBalance());
		
	}
	
	
	//Withdraw
	public void withDrawAmount(double withDrawAmount) 
	{
		if(withDrawAmount>=100)
		{
			if(withDrawAmount<=atm.getBalance()) 
			{
			     System.out.println("collect the cash : " +withDrawAmount);
			     atm.setBalance(atm.getBalance()-withDrawAmount);
			     miniStmt.put(withDrawAmount," Amount Withdrawn");
			     viewBalance();
			}
			else
			{
				System.out.println("Insuffient Amount");
			}
		}
		else {
			System.out.println("To WithDraw amount atleast You must have 100 in the account");
		}
		
	}
	
	
//	private double WithDrawAmount() {
//		
//		return 0;
//	}


	//Deposit
	public void depositAmount(double depositAmount)
	{
		System.out.println("deposited Amount is : " +depositAmount);
		atm.setBalance(atm.getBalance()+depositAmount);
		miniStmt.put(depositAmount,"Deposited");
		viewBalance();
		
	}
	
	//View Statement
	public void viewMiniStatement() 
	{
		for( double bal:miniStmt.keySet()) {
			System.out.println(bal+" " +miniStmt.get(bal));
			
		}
		
		
		
	}
	
	
	

}
