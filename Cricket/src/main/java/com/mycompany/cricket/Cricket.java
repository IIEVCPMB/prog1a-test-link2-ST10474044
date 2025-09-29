/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.cricket;

/**
 *
 * @author lab_services_student
 */
public abstract class Cricket implements ICricket {
    private String batsmanName;
    private String stadiumName;
    private int totalRuns;

    
    public Cricket(String batsmanName, String stadiumName, int totalRuns) {
        this.batsmanName = batsmanName;
        this.stadiumName = stadiumName;
        this.totalRuns = totalRuns;
    }
//getters are required to access the private class variables outside of the class
    @Override
    public String getBatsman() {
        return batsmanName;
    }

    @Override
    public String getStadium() {
        return stadiumName;
    }

    @Override
    public int getRunsScored() {
        return totalRuns;
    }

    public abstract void displayDetails();
}

