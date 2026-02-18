package main;

import java.util.Scanner;

import service.BankService;

public class BankManagement {

	public static void main(String[] args) {
		BankService obj = new BankService();
		Scanner sc = new Scanner(System.in);
		int service;
		do {
		System.out.println("enter your serice\n"
				+"1.Create Customer\n"
				+"2.Create Account\n"
				+"3.Deposite Account\n"
				+"4.WithdDraw Amount\n"
				+"5.View Balance\n"
				+"6.View Account\n"
				+"7.Exit\n"
				+"**************************\n");
		 service = sc.nextInt();
		switch(service) {
		case 1->{
			System.out.println("Enter Customer Id");
			int id = sc.nextInt();
			System.out.println("Enter name");
			String name = sc.next();
			obj.createCustomer(id, name);
			}
		case 2->{
			System.out.println("Enter Account Number");
			int acc_no = sc.nextInt();
			System.out.println("Enter bank Name");
			String name = sc.next();
			System.out.println("Enter Customer id");
			int cus_id = sc.nextInt();
			System.out.println("Enter AccountType");
			String type = sc.next();
			System.out.println("Enter Balance");
			double balance = sc.nextDouble();
			obj.createAccount(acc_no,name,cus_id,type,balance);
				}
			
		case 3->{
			System.out.println("Enter Account Number");
		int acc_no=sc.nextInt();
		System.out.println("Enter amount to deposite");
		double amount=sc.nextDouble();
		obj.deposit(acc_no,amount);
		}
		case 4-> {
			System.out.println("Enter Account Number");
			int acc_no=sc.nextInt();
			System.out.println("Enter amount to withdraw");
			double amount=sc.nextDouble();
			obj.withdraw(acc_no,amount);
		}
		case 5->{
			System.out.println("Enter Account Number");
			int acc_no=sc.nextInt();
			obj.viewBalance(acc_no);
		}
		case 6->{
			System.out.println("Enter Account Number");
			int acc_no=sc.nextInt();
			obj.viewProfile(acc_no);
		
	}
		case 7->{
			System.out.println(" Thankyou for visiting");
	}default->{
		System.out.println("Invalid Service");
	}
	}
	}while(service!=7);
	}
}
