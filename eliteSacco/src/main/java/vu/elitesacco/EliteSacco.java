package vu.elitesacco;

import java.util.Scanner;
public class EliteSacco {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        
        System.out.print("Enter principal amount (UGX): ");
        double principal = scanner.nextDouble();
        System.out.print("Enter time period (years): ");
        int time = scanner.nextInt();
        double rate = 0.05; // 5% interest rate

        
       
        double amountFor = principal;
        for (int i = 1; i <= time; i++) {
            amountFor = principal * (1 + rate * i);
            System.out.printf("Year %d: Amount = UGX %.2f%n", i, amountFor);
        }

        scanner.close();
    }
}



