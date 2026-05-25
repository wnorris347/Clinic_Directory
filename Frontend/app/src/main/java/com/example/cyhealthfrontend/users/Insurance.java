package com.example.cyhealthfrontend.users;

import java.util.ArrayList;

public class Insurance {
    /**
     * Insurance object ID.
     */
    private int id;
    /**
     * Policy Number for this Insurance plan.
     */
    private long policyNo;
    /**
     * ArrayList containing all Dependents on this Insurance plan.
     */
    private ArrayList<String> dependents;
    /**
     * Name of the Policy Holder and Provider for this Insurance plan.
     */
    private String policyHolder, provider;
    /**
     * Patient on this Insurance plan.
     */
    private UserInfo patient;


    /**
     * Constructor for an Insurance object.
     * @param id Insurance object ID.
     * @param policyNo Insurance Policy Number.
     * @param dependents List of Dependents on this plan.
     * @param policyHolder Name of the Insurance Policy Holder.
     * @param provider Name of the Provider for this Insurance.
     * @param patient Patient on this Insurance plan.
     */
    public Insurance(int id, long policyNo, ArrayList<String> dependents, String policyHolder, String provider, UserInfo patient)   {
        this.id = id;
        this.policyNo = policyNo;
        this.dependents = dependents;
        this.policyHolder = policyHolder;
        this.provider = provider;
        this.patient = patient;
    }


    /**
     * Gets the ID for this Insurance object.
     * @return
     */
    public int getId()  {
        return id;
    }


    /**
     * Gets the Policy Number for this Insurance.
     * @return
     */
    public long getPolicyNo()   {
        return policyNo;
    }


    /**
     * Gets the list of Dependents on this Insurance plan.
     * @return
     */
    public ArrayList<String> getDependents()    {
        return dependents;
    }


    /**
     * Gets the Policy Holder for this Insurance plan.
     * @return
     */
    public String getPolicyHolder() {
        return policyHolder;
    }


    /**
     * Gets the Provider for this Insurance plan.
     * @return
     */
    public String getProvider() {
        return provider;
    }


    /**
     * Gets the Patient on this Insurance plan.
     * @return
     */
    public UserInfo getPatient()    {
        return patient;
    }
}