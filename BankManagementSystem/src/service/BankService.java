package service;

import java.util.HashMap;

import model.Account;
import model.CurrentAccount;
import model.Customer;
import model.SavingAccount;

public class BankService {

	HashMap<Integer,Customer> customers = new HashMap<Integer,Customer>();
	HashMap<Integer,Account> accounts = new HashMap<Integer,Account>();
	
	public void createCustomer(int id,String name) {
		Customer customer = new Customer(id, name);
		customers.put(id, customer);
		System.out.println("Customer Created Successfully");
	}

	public void createAccount(int acc_no, String name, int cus_id, String type, double balance) {
		if(customers.containsKey(cus_id)) {
		if(type.equalsIgnoreCase("Savings")) {
			Account account = new SavingAccount(acc_no,name,customers.get(cus_id),balance);
			accounts.put(acc_no, account);
			System.out.println("Savings account Create Successfully.....");	
		}
		
		else {
			if(type.equalsIgnoreCase("Current")) {
				Account account = new CurrentAccount(acc_no,name,customers.get(cus_id),balance);
				accounts.put(acc_no, account);
				System.out.println("Current account Create Successfully.....");	
			}
			else {
			System.out.println("Invalid Account Type....");
		}
			
		}
		}
		else {
			System.out.println("Invalid Customer Id ....");
		}
	}

	public void deposit(int acc_no, double amount) {
		if(accounts.containsKey(acc_no)) {
			Account account=accounts.get(acc_no);
			account.deposit(amount);
			System.out.println("Deposited Successfully.....CurrentBalance"+account.getBalance());
			
		}else {
			System.out.println("Invalid AccountNumber.......");
		}
	}

	public void withdraw(int acc_no, double amount) {
		if(accounts.containsKey(acc_no)) {
			Account account=accounts.get(acc_no);
			if(account.withdraw(amount)) {
			account.deposit(amount);
			System.out.println("Withdraw Successfully.....CurrentBalance"+account.getBalance());
			}
		}else {
			System.out.println("Invalid AccountNumber.......");
		}
	}

	public void viewBalance(int acc_no) {
		if(accounts.containsKey(acc_no)) {
			Account account=accounts.get(acc_no);
			
			System.out.println("CurrentBalance"+account.getBalance());
			
		}else {
			System.out.println("Invalid AccountNumber.......");
		}
		
	}

	public void viewProfile(int acc_no) {
		if(accounts.containsKey(acc_no)) {
			Account account = accounts.get(acc_no);
			System.out.println("Account Details: "+account);
		}
		else {
			System.out.println("Invalid Account Number.");
		}
		
	}
}
