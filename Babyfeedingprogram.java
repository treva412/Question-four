/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.babyfeedingprogram;

/**
 *
 * @author VU-STUDENT
 */
public class Babyfeedingprogram {
   
    public static void main(String[] args) {
        // Constants
        final double CUP_CAPACITY = 0.5; 
        final int PORRIDGE_FEED_INTERVAL = 45; 
        final int MILK_FEED_INTERVAL = 30;
        
      
        double porridgeLiters = 2.0;
        double milkLiters = 2.0;
        
        int porridgeFeeds = (int)(porridgeLiters / CUP_CAPACITY);
        int milkFeeds = (int)(milkLiters / CUP_CAPACITY);
        
        int totalTime = 0;
       
        int porridgeCount = 0;
        int milkCount = 0;
        
        while (porridgeCount < porridgeFeeds || milkCount < milkFeeds) {
            
            if (porridgeCount < porridgeFeeds) {
                totalTime += PORRIDGE_FEED_INTERVAL;
                porridgeCount++;
                System.out.println("Porridge feed " + porridgeCount + " - Total time: " + totalTime + " minutes");
            }
            
            if (milkCount < milkFeeds) {
                totalTime += MILK_FEED_INTERVAL;
                milkCount++;
                System.out.println("Milk feed " + milkCount + " - Total time: " + totalTime + " minutes");
            }
        }
        
        // Convert total time to hours and minutes
        int hours = totalTime / 60;
        int minutes = totalTime % 60;
        
        System.out.println("\n=== FEEDING SUMMARY ===");
        System.out.println("Total porridge feeds: " + porridgeFeeds);
        System.out.println("Total milk feeds: " + milkFeeds);
        System.out.println("Total time required: " + hours + " hours and " + minutes + " minutes");
        System.out.println("Total minutes: " + totalTime);
    }
}


