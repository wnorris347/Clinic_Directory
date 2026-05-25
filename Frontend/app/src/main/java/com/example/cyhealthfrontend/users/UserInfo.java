package com.example.cyhealthfrontend.users;

import java.time.LocalDate;


/**
 * @author Em Bradley-DeHaan
 */

/**
 *
 * UserInfo class designed to use for communication with the server
 *
 */
public class UserInfo {
    /**
     * UserInfo ID.
     */
    private int id;
    /**
     * First Name of this UserInfo object.
     */
    private String firstName;
    /**
     * Last Name of this UserInfo object.
     */
    private String lastName;
    /**
     * Email for this UserInfo object.
     */
    private String email;
    /**
     * Phone Number for this UserInfo object.
     */
    private String phone_number;
    /**
     * Social Security Number for this UserInfo object.
     */
    private String ssn;
    /**
     * Home Address for this UserInfo object.
     */
    private String address;
    /**
     * Date of Birth for this UserInfo object.
     */
    private LocalDate dob;


    /**
     * Constructor for a UserInfo object for patients.
     * @param id UserInfo ID.
     * @param firstName First Name for this UserInfo.
     * @param lastName Last Name for this UserInfo.
     * @param email Email for this UserInfo.
     * @param phone_number Phone Number for this UserInfo.
     * @param ssn Social Security Number for this UserInfo.
     * @param address Home address for this UserInfo.
     * @param dob Date of Birth for this UserInfo.
     */
    public UserInfo(int id, String firstName, String lastName, String email, String phone_number, String ssn, String address, LocalDate dob)   {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone_number = phone_number;
        this.ssn = ssn;
        this.dob = dob;
        this.address = address;
    }


    /**
     * Constructor for a UserInfo object for workers.
     * @param id UserInfo ID.
     * @param firstName First Name for this UserInfo.
     * @param lastName Last Name for this UserInfo.
     * @param email Email for this UserInfo.
     * @param phone_number Phone Number for this UserInfo.
     * @param ssn Social Security Number for this UserInfo.
     */
    public UserInfo(int id, String firstName, String lastName, String email, String phone_number, String ssn)   {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone_number = phone_number;
        this.ssn = ssn;
    }


    /**
     * Get UserInfo ID.
     * @return
     */
    public int getId()  {
        return id;
    }


    /**
     * Gets the First Name of this UserInfo object.
     * @return
     */
    public String getFirstName()    {
        return firstName;
    }


    /**
     * Gets the Last Name of this UserInfo object.
     * @return
     */
    public String getLastName() {
        return lastName;
    }


    /**
     * Gets the Email of this UserInfo object.
     * @return
     */
    public String getEmail()    {
        return email;
    }


    /**
     * Gets the Phone Number of this UserInfo object.
     * @return
     */
    public String getPhoneNumber() {
        return phone_number;
    }


    /**
     * Gets the Date of Birth from this UserInfo object.
     * @return
     */
    public LocalDate getDob()  {
        return dob;
    }


    /**
     * Gets the Home Address from this UserInfo object.
     * @return
     */
    public String getAddress()  {
        return address;
    }


    /**
     * Gets the Social Security Number of this User.
     * @return
     */
    public String getSsn()  {
        return ssn;
    }


    /**
     * Sets the ID for this UserInfo.
     * @param id ID to set.
     */
    public void setId(int id)   {
        this.id = id;
    }


    /**
     * Sets the First Name for this UserInfo object.
     * @param firstName First Name to set.
     */
    public void setFirstName(String firstName)  {
        this.firstName = firstName;
    }


    /**
     * Sets the Last Name for this UserInfo object.
     * @param lastName Last Name to set.
     */
    public void setLastName(String lastName)    {
        this.lastName = lastName;
    }


    /**
     * Sets the email for this UserInfo object.
     * @param email
     */
    public void setEmail(String email)  {
        this.email = email;
    }


    /**
     * Sets the Phone Number for this UserInfo object.
     * @param phone_number Phone Number to set.
     */
    public void setPhoneNumber(String phone_number)    {
        this.phone_number = phone_number;
    }


    /**
     * Sets the Social Security Number for this UserInfo object.
     * @param ssn Social Security Number to set.
     */
    public void setSsn(String ssn)  {
        this.ssn = ssn;
    }
}
