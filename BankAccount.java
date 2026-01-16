
public class BankAccount {
	 private String accountHolder;

	    private double balance;

	    private String accountNumber;


	    public BankAccount(String accountHolder, String accountNumber, double initialDeposit) {

	        this.accountHolder = accountHolder;

	        this.accountNumber = accountNumber;

	        this.balance = initialDeposit;

	    }


	    public String getAccountHolder() {

	        return accountHolder;

	    }


	    public double getBalance() {

	        return balance;

	    }


	    public void deposit(double amount) {

	        if (amount >0) {

	            balance += amount;

	            System.out.println("Deposited: $" + amount);

	        } else {

	            System.out.println("Invalid deposit amount.");

	        }

	    }


	    public void withdraw(double amount) {

	        if (amount > 1000) {

	           System.out.println("withdrawal limit exceeded. Max is $1000.");}

	          

	         else if (amount > 0 && amount <= balance) {

	        	 balance -= amount;
	             System.out.println("Withdrew: $" + amount);
	             if (balance < 0) {
	                 balance -= 10; 
	                 System.out.println("Overdraft fee applied: $10");
	        } 
	             else if (amount <= 0){
	            	 System.out.println("Invalid withdrawal amount.");
             }
	             else {

	            System.out.println("Insufficient funds.");

	        }
	         }

	    }


	  

	    public void printAccountDetails() {

	        System.out.println("Account Holder: " + accountHolder);

	        System.out.println("Account Number: " + accountNumber);

	        System.out.println("Current Balance: $" + balance);

	    }

	}


