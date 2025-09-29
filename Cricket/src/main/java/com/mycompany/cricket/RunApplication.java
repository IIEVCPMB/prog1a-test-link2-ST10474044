/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cricket;
import java.util.Scanner;

/**
 *
 * @author lab_services_student
 */

public class RunApplication {
     public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

       // User input is required, so a Scanner will be used to capture data
        System.out.print("The cricketer name: ");
        String batsmanName = scanner.nextLine();

        System.out.print("Enter the stadium: ");
        String stadiumName = scanner.nextLine();
         
        System.out.print("Enter the total runs scored by " +batsmanName+" : ");
        int totalRuns = scanner.nextInt();
       
        CricketRunsScored runs = new CricketRunsScored(batsmanName, stadiumName, totalRuns);
        runs.displayDetails();

        scanner.close();
     }
}
    

//God help me if this formatting isn't symmetrical. 