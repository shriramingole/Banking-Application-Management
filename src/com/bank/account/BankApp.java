package com.bank.account;

import java.util.Scanner;

public class BankApp {
	

    public static void main(String[] args) {

        BankService service = new BankService();

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n--- Banking System ---");

            System.out.println("1 Create Account");
            System.out.println("2 Deposit");
            System.out.println("3 Withdraw");
            System.out.println("4 Check Balance");
            System.out.println("5 Exit");

            System.out.println("Enter Choice:");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    service.createAccount();
                    break;

                case 2:
                    service.deposit();
                    break;

                case 3:
                    service.withdraw();
                    break;

                case 4:
                    service.checkBalance();
                    break;

                case 5:
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");

            }

        }


    }
}
