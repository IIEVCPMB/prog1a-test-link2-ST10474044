/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cricket;

/**
 *
 * @author lab_services_student
 */
//An abstract class has been created by inserting the word 'abstract' to the class definition 
 public class CricketRunsScored extends Cricket {
    
     //Creating the constructor by beginning with public and following with the class name
     //Parameters of the parent class are called
    public CricketRunsScored(String batsmanName, String stadiumName, int totalRuns) {
        super(batsmanName, stadiumName, totalRuns); // The first line of the constructor must be super in order to call the parent class
    }

    
    @Override
    public void displayDetails() {
        System.out.println("BATSMAN RUNS SCORED REPORT");
        System.out.println("*********************");
        System.out.println("CRICKET PLAYER: " + getBatsman());
        System.out.println("STADIUM: " + getStadium());
        System.out.println("TOTAL RUNS SCORED: " + getRunsScored());
    }
}
    

