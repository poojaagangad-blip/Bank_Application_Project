package com.fullstack.service;

import java.util.Scanner;

public class CustomerService {
	double custAccBal = 10000;
	int amount, otp, generatedOTP;
	Scanner scanner = new Scanner(System.in);

	public void deposite() {
		System.out.println("\n Befour Deposite Cust Acc Balance:" + custAccBal);
		System.out.println("\n Please enter amount for deposit:");
		amount = scanner.nextInt();
		custAccBal += amount;
		System.out.println("\n After Deposit Cust Acc Balance:" + custAccBal);
		System.out.println("\n Please enter amount for withdraw:");

	}

	public void withdraw() {

		System.out.println("\n Before withdraw Cust Acc Bal:" + custAccBal);
		System.out.println("\n Please enter amount for withdraw:");
		amount = scanner.nextInt();
		if (custAccBal > amount) {
			custAccBal -= amount;
			System.out.println("\n After withdraw Cust Acc Balance:" + custAccBal);
		} else {
			System.out.println("\n Insufficient Fund");
		}
	}

	public void transfer() {
		System.out.println("\n Befour Transfer Cust Acc Balance:" + custAccBal);
		
		System.out.println("\n Please enter amount for transfer:");
		
		amount = scanner.nextInt();
		
		if (custAccBal > amount) {
          generatedOTP = generateOTP();
          
          System.out.println("\n Please enter OTP: "+generatedOTP);
          otp = scanner.nextInt();
          
          if(generatedOTP == otp) {
        	  custAccBal-=amount;
        	  System.out.println("\n After Transfer Cust Acc Bal:" +custAccBal); 
          }
          else 
          {
        	 System.out.println("Invalid OTP...");
          }
		} else
		{
			System.out.println("Insufficient Fund...");
		//	System.exit(0);
		}

	}

	public void logout() {
		System.out.println("Logout Successfully !!!");
		System.exit(0);
	}

	int generateOTP() {
		return (int) (Math.random() * 9000 + 1000);
	}
}
