package com.bank.account;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class BankService {

	Connection con = DBConnection.getConnection();
	Scanner sc = new Scanner(System.in);

	// Create Account
	public void createAccount() {

		try {

			System.out.println("Enter Name:");
			String name = sc.nextLine();

			System.out.println("Enter Initial Balance:");
			double balance = sc.nextDouble();

			String query = "INSERT INTO account(name,balance) VALUES(?,?)";

			PreparedStatement ps = con.prepareStatement(query);

			ps.setString(1, name);
			ps.setDouble(2, balance);

			int result = ps.executeUpdate();

			if (result > 0) {
				System.out.println("Account Created Successfully");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	// Deposit Money
	public void deposit() {

		try {

			System.out.println("Enter Account Number:");
			int acc = sc.nextInt();

			System.out.println("Enter Amount:");
			double amount = sc.nextDouble();

			String query = "UPDATE account SET balance = balance + ? WHERE account_number = ?";

			PreparedStatement ps = con.prepareStatement(query);

			ps.setDouble(1, amount);
			ps.setInt(2, acc);

			ps.executeUpdate();

			System.out.println("Deposit Successful");

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	// Withdraw Money
	public void withdraw() {

		try {

			System.out.println("Enter Account Number:");
			int acc = sc.nextInt();

			System.out.println("Enter Amount:");
			double amount = sc.nextDouble();

			String query = "UPDATE account SET balance = balance - ? WHERE account_number = ?";

			PreparedStatement ps = con.prepareStatement(query);

			ps.setDouble(1, amount);
			ps.setInt(2, acc);

			ps.executeUpdate();

			System.out.println("Withdraw Successful");

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	// Check Balance
	public void checkBalance() {

		try {

			System.out.println("Enter Account Number:");
			int acc = sc.nextInt();

			String query = "SELECT balance FROM account WHERE account_number=?";

			PreparedStatement ps = con.prepareStatement(query);

			ps.setInt(1, acc);

			ResultSet rs = ps.executeQuery();

			if (rs.next()) {

				System.out.println("Balance: " + rs.getDouble("balance"));

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
