/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.cricketreport;

/**
 *
 * @author lab_services_student
 */

import java.util.Scanner;

public class CricketReport {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Create separate arrays for strings and integers
        //Strings will be used for player names and stadiums
        String[] players = {"Jacques Kallis", "Hashim Amla", "AB de Villiers"};
        String[] stadiums = {"Kingsmead","St Georges", "Wanderers"};  

        //Integers will be used to store the number of runs
        int[][] runs = new int[][]{{5000,3800,4200},{3500,3700,3900},{6200,5000,5200}};

        System.out.println("SA CRICKETER APPLICATION");
         System.out.println("\n-------------------------");

       //I hope this works. Lord save me
        for (int i = 0; i < players.length; i++) {
            for (int j = 0; j < stadiums.length; j++) {
                System.out.print("Enter the number of runs scored by " 
                    + players[i] + " at " + stadiums[j] + ": ");
               
            }
        }
        System.out.println("\n-------------------------");
        System.out.println("\nRUNS SCORED REPORT");
        System.out.println("\n-------------------------");

        for (int i = 0; i < players.length; i++) {
            for (int j = 0; j < stadiums.length; j++) {
                System.out.println("Enter the number of runs scored by " 
                    + players[i] + " at " + stadiums[j] + " : " + runs[i][j]);
            }
        }

        System.out.println();

        int[] stadiumTotals = new int[stadiums.length];
        for (int j = 0; j < stadiums.length; j++) {
            int sum = 0;
            for (int i = 0; i < players.length; i++) {
                sum += runs[i][j];
            }
        System.out.println("\n-------------------------");
        System.out.println("\nTOTAL RUNS AT STADIUMS");
        System.out.println("\n-------------------------");
        
            stadiumTotals[j] = sum;
            System.out.println( stadiums[j] + " : " + sum);
        }

        System.out.println();

      
        int maxIndex = 0;
        for (int j = 1; j < stadiums.length; j++) {
            if (stadiumTotals[j] > stadiumTotals[maxIndex]) {
                maxIndex = j;
            }
        }

        System.out.println("STADIUM WITH THE MOST RUNS:  " );

        sc.close();
    }
}

      
    
   

