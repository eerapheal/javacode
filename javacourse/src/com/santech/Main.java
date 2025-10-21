package com.santech;

import java.awt.Point;
import java.text.NumberFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner input = new Scanner(System.in);
		
        // Get user input
        System.out.print("Enter loan amount ($): ");
        double principal = input.nextDouble();
        while(principal < 1000 || principal > 1000000) {
        	System.out.println(" enter amount between 1000 to 1000000");
        	System.out.print("Enter loan amount ($): ");
            principal = input.nextDouble();
        }
        
        System.out.print("Enter annual interest rate (%): ");
        double annualInterestRate = input.nextDouble();
        while(annualInterestRate <=0 || annualInterestRate >= 30) {
            System.out.println("Enter number greater than 0 and less than or eqoul to 30");
            System.out.print("Enter annual interest rate (%):  ");
            annualInterestRate = input.nextDouble();
        };
        
        System.out.print("Enter loan term (years): ");
        int years = input.nextInt();

//        double MonthlyInterestRate = annualInterestRate /12;
        double monthlyRate = (annualInterestRate / 100) / 12; // monthly interest rate
        int totalPayments = years * 12; // total number of payments

        // Mortgage formula: M = P * [r(1 + r)^n] / [(1 + r)^n - 1]
        double monthlyPayment = principal *
                (monthlyRate * Math.pow(1 + monthlyRate, totalPayments)) /
                (Math.pow(1 + monthlyRate, totalPayments) - 1);
        
        System.out.println("Your morgage is:" + monthlyPayment);

	}

}
