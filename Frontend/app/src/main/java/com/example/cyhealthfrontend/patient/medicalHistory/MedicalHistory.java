package com.example.cyhealthfrontend.patient.medicalHistory;

/**
 * @author Em Bradley-DeHaan
 */

import java.util.ArrayList;

/**
 *
 * MedicalHistory class to be used in the Medical History view for Patients. Will be comprised of
 * the diagnosis, relatives who have it, and a description if needed.
 *
 */
public class MedicalHistory {
    private String diagnosis;
    private ArrayList<String> recipients;
    private String comments;


    /**
     * Constructor for a MedicalHistory object.
     * @param diagnosis Name of diagnosis.
     * @param recipients ArrayList comprised of recipients of the diagnosis.
     * @param comments Description containing any additional comments.
     */
    public MedicalHistory(String diagnosis, ArrayList<String> recipients, String comments) {
        this.diagnosis = diagnosis;
        this.recipients = recipients;
        this.comments = comments;
    }


    /**
     * Gets the name of the Diagnosis for this MedicalHistory.
     * @return
     */
    public String getDiagnosis()    {
        return diagnosis;
    }


    /**
     * Gets the ArrayList containing the names of recipients of this diagnosis for this
     * MedicalHistory.
     * @return
     */
    public ArrayList<String> getRecipients()    {
        return recipients;
    }


    /**
     * Gets the additional comments, if any, for this MedicalHistory.
     * @return
     */
    public String getComments()  {
        return comments;
    }


    /**
     * Sets the name of diagnosis to the specified name for this MedicalHistory.
     * @param diagnosis Name of diagnosis.
     */
    public void setDiagnosis(String diagnosis)  {
        this.diagnosis = diagnosis;
    }


    /**
     * Sets the ArrayList of recipient names to the specified list for this MedicalHistory.
     * @param recipients ArrayList of recipient names to set.
     */
    public void setRecipients(ArrayList<String> recipients) {
        this.recipients = recipients;
    }


    /**
     * Sets the body of additional comments to the specified String for this MedicalHistory.
     * @param comments Additional comments to set.
     */
    public void setComments(String comments)  {
        this.comments = comments;
    }
}
