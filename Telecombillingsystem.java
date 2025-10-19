/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.telecombillingsystem;
 import java.util.Scanner;
/**
 *
 * @author VU-STUDENT
 */
public class Telecombillingsystem {

    public static void main(String[] args) {
       
        final double SERVICE_CHARGE_RATE = 0.10; 
        final int CALL_RATE_PER_SECOND = 200; 
        
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter amount of airtime loaded (UGX): ");
        double airtimeLoaded = scanner.nextDouble();
     
        System.out.print("Enter call duration in minutes: ");
        int callMinutes = scanner.nextInt();
        
        scanner.close();
        
        double serviceCharge = airtimeLoaded * SERVICE_CHARGE_RATE;
    
        double initialBalance = airtimeLoaded - serviceCharge;
  
        int callSeconds = callMinutes * 60;
        double callCost = callSeconds * CALL_RATE_PER_SECOND;
       
        double finalBalance = initialBalance - callCost;
      
        System.out.println("\n=== BILLING SUMMARY ===");
        System.out.printf("Airtime loaded: UGX %.2f%n", airtimeLoaded);
        System.out.printf("Service charge (10%%): UGX %.2f%n", serviceCharge);
        System.out.printf("Initial balance: UGX %.2f%n", initialBalance);
        System.out.println("Call duration: " + callMinutes + " minutes (" + callSeconds + " seconds)");
        System.out.printf("Call cost: UGX %.2f%n", callCost);
        System.out.printf("Final balance: UGX %.2f%n", finalBalance);
      
        if (finalBalance < 0) {
            System.out.println("WARNING: Insufficient balance! You owe: UGX " + Math.abs(finalBalance));
        }
    }
}
    

