package com.example.cyhealthfrontend.patient.diagnoses;

/**
 * @author Em Bradley-DeHaan
 */

import java.time.LocalDate;

/**
 *
 * Diagnosis class used in the DiagnosesAdapter to display the Patient's specific diagnosis name,
 * date diagnosed, and--if any--additional comments for this Diagnosis.
 *
 */
public class Diagnosis {
    /**
     * Name of the Diagnosis.
     */
    private String name;
    /**
     * Additional comments, if any, for this Diagnosis.
     */
    private String comments;
    /**
     * Date when diagnosed by a care provider for this Diagnosis.
     */
    private LocalDate dateDiagnosed;


    /**
     * Constructor for a Diagnosis object.
     * @param name Name of the Diagnosis.
     * @param comments Comments for this Diagnosis.
     */
    public Diagnosis(String name, String comments, LocalDate dateDiagnosed)  {
        this.name = name;
        this.comments = comments;
        this.dateDiagnosed = dateDiagnosed;
    }


    /**
     * Gets the name for this Diagnosis.
     * @return
     */
    public String getName() {
        return name;
    }


    /**
     * Gets the comments for this Diagnosis.
     * @return
     */
    public String getComments() {
        return comments;
    }


    /**
     * Gets the date of diagnosis for this Diagnosis.
     * @return
     */
    public LocalDate getDateDiagnosed() {
        return dateDiagnosed;
    }


    /**
     * Sets the name of this Diagnosis to the specified name.
     * @param name Name for setting this Diagnosis.
     */
    public void setName(String name)    {
        this.name = name;
    }


    /**
     * Sets the comments for this Diagnosis.
     * @param comments Comments for setting for this Diagnosis.
     */
    public void setComments(String comments) {
        this.comments = comments;
    }


    /**
     * Sets the date diagnosed for this Diagnosis.
     * @param dateDiagnosed Date diagnosed by a care provider.
     */
    public void setDateDiagnosed(LocalDate dateDiagnosed)   {
        this.dateDiagnosed = dateDiagnosed;
    }
}
