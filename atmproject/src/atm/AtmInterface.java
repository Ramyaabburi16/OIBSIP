package atm;

public interface AtmInterface {
	
	
	//Abstract Methods
	public void viewBalance();
	public void withDrawAmount(double withdrawAmount);
	public void depositAmount(double depositAmount);
	public void viewMiniStatement();

}
