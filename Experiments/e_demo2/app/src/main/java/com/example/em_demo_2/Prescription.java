package com.example.em_demo_2;

/**
 *
 * @author emmieb, wnorris
 *
 * This class contains information specific to each prescription. It consists of the name, dosage, doctor who assigned the drug,
 * and the amount (30-day, 60-day).
 */
public class Prescription {

    /**
     * Instance variables unique to each prescription:
     */
    private String name;
    private int dosage;
    //private String assignedDoctor;
    private int amount;

    /**
     * Constructor for Medication prescribed to a patient.
     * @param name                      Name of drug
     * @param dosage                    Dosage prescribed
     * @param amount                    Amount of pills/capsules supplied per refill
     */
    public Prescription(String name, int dosage, int amount) {
        this.name = name;
        this.dosage = dosage;
        //this.assignedDoctor = assignedDoctor;
        this.amount = amount;
    }


    /**
     * General getter and setter methods for this class:
     */
    public String getName() {
        return name;
    }

    public int getDosage()  {
        return dosage;
    }

//    public String getAssignedDoctor()   {
//        return assignedDoctor;
//    }

    public int getAmount()  {
        return amount;
    }

    public void setDosage(int dosage)   {
        this.dosage = dosage;
    }

    public void setAmount(int amount)   {
        this.amount = amount;
    }
}
