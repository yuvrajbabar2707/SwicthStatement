package com.adhii;
import java.util.Scanner;
public class SwicthStatement
{
	
	  public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        double balance = 5000;

	        System.out.println("----- ATM MACHINE -----");
	        System.out.println("1. Money Withdraw");
	        System.out.println("2. Check Balance");
	        System.out.println("3. Deposit Money");
	        System.out.println("4. Exit");

	       
	        int choice = sc.nextInt();

	        switch (choice) {

	        case 1:
	            System.out.println("Enter withdraw amount");
	            double amount = sc.nextDouble();

	            if (amount <= balance) {
	                balance = balance - amount;
	                System.out.println("Withdrawal successful");
	                System.out.println("Remaining balance : " + balance);
	            } 
	            else {
	                System.out.println("Insufficient balance");
	            }
	            break;

	        case 2:
	            System.out.println("Your current balance is : " + balance);
	            break;

	        case 3:
	            System.out.println("Enter deposit amount");
	            double dAmount = sc.nextDouble();

	            balance = balance + dAmount;

	            System.out.println("Updated balance : " + balance);
	            break;

	        case 4:
	            System.out.println("Thank you, visit again");
	            break;

	        default:
	            System.out.println("Invalid option, please select correct choice");
	        }

	        sc.close();
	    }
	}
