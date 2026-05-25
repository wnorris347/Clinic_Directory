package com.example.cyhealthfrontend.prescriptions;

/**
 * @author Em Bradley-DeHaan
 */
/**
 * This class contains information specific to each prescription. It consists of the id, name, dosage, unit, form,
 * amount (30-day, 60-day), and refill status.
 *
 */
public class Prescription {
    /**
     * ID of this Prescription.
     */
    private int id;
    /**
     * Name of this Prescription.
     */
    private String name;
    /**
     * Prescribed dosage of this Prescription.
     */
    private int dosage;
    /**
     * Unit of dosage for this Prescription.
     */
    private String unit;
    /**
     * Amount (in days) prescribed for this Prescription.
     */
    private int amount;
    /**
     * Prescribed form of this Prescription.
     */
    private String form;
    /**
     * Refill status of this Prescription.
     */
    private boolean needRefill;

    /**
     * @author Em Bradley-DeHaan
     *
     * Constructor for Medication prescribed to a Patient.
     *
     * @param name Name of drug
     * @param dosage Dosage prescribed
     * @param unit Prescribed dosage unit
     * @param amount Amount of pills/capsules supplied per refill
     * @param needRefill Prescription refill status
     */
    public Prescription(int id, String name, int dosage, String unit, String form, int amount, boolean needRefill) {
        this.id = id;
        this.name = name;
        this.dosage = dosage;
        this.unit = unit;
        this.form = form;
        this.amount = amount;
        this.needRefill = needRefill;
    }

    /**
     * Gets the ID of this Prescription.
     *
     * @return Prescription ID
     */
    public int getId()  {
        return id;
    }

    /**
     * Gets the name of this Prescription.
     *
     * @return Prescription name
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the prescribed dosage of this Prescription.
     *
     * @return Prescribed Prescription dosage
     */
    public int getDosage()  {
        return dosage;
    }

    /**
     * Gets the units for the dosage of this Prescription.
     *
     * @return Prescription dosage units.
     */
    public String getUnit()    {
        return unit;
    }

    /**
     * Gets the prescribed form of this Prescription.
     *
     * @return Prescription form
     */
    public String getForm() {
        return form;
    }

    /**
     * Gets the prescribed amount (in days) of this Prescription.
     *
     * @return Prescription amount
     */
    public int getAmount()  {
        return amount;
    }

    /**
     * Gets the boolean value needRefill, which determines if
     * this Prescription is in need of a refill.
     *
     * @return Prescription refill status
     */
    public boolean getNeedRefill()  {
        return needRefill;
    }

    /**
     * Sets this Prescription's id with the specified id.
     *
     * @param id ID value to set
     */
    public void setId(int id)    {
        this.id = id;
    }

    /**
     * Sets this Prescription's prescribed dosage with the specified
     * dosage.
     *
     * @param dosage Prescribed dosage to set
     */
    public void setDosage(int dosage)   {
        this.dosage = dosage;
    }

    /**
     * Sets this Prescription's prescribed form with the specified
     * form.
     *
     * @param form Prescribed form to set.
     */
    public void setForm(String form)    {
        this.form = form;
    }

    /**
     * Sets this Prescription's amount (in days) with the specified amount.
     *
     * @param amount Prescribed dosage amount to set
     */
    public void setAmount(int amount)   {
        this.amount = amount;
    }

    /**
     * Sets this Prescription's refill status.
     *
     * @param needRefill Prescription refill status to set
     */
    public void setNeedRefill(boolean needRefill)   {
        this.needRefill = needRefill;
    }
}
