package com.pluralsight;

import java.util.Scanner;

public class MortgageCalculator {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("-- welcome to the Mortgage Calculator!-- /n");
        System.out.print("-- let's figure out your monthly payment and interest!-- /n");
        System.out.print("please enter the principal: ");
        double p = scan.nextDouble();

        System.out.print("please enter the interest rate percentage: ");
        double r = scan.nextDouble() / 100; // convert percentage to decimal

        System.out.print("please enter the loan length (in years): ");
        int loanLength = scan.nextInt();

        double i = r / 12; // interest divided by month
        double n = 12 * loanLength;

        //m = p x (i * (1 + i)^n / (1 + i)^n ) - 1);

        double m = p * (i * math.pow(1 + i, n)) / (math.pow(1 + i,n) -1); // monthly payment



    }

}

