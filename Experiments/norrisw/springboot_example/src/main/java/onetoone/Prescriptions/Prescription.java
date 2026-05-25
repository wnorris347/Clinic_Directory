package onetoone.Prescriptions;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToOne;

import com.fasterxml.jackson.annotation.JsonIgnore;

import onetoone.Users.User;
import onetoone.Doctors.Doctor;

/**
 * 
 * @author Vivek Bengre
 */ 

@Entity
public class Prescription {
    
    /* 
     * The annotation @ID marks the field below as the primary key for the table created by springboot
     * The @GeneratedValue generates a value if not already present, The strategy in this case is to start from 1 and increment for each table
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private String drug;
    private String dosage;
    private String form;    //Ointment, tablets, capsules, etc.
    private int numOfDoses;
    private Doctor provider;

    /*
     * @OneToOne creates a relation between the current entity/table(Laptop) with the entity/table defined below it(User)
     * @JsonIgnore is to assure that there is no infinite loop while returning either user/laptop objects (laptop->user->laptop->...)
     */
    @OneToOne
    @JsonIgnore
    private User user;

    public Prescription(String name, String drug, String dosage, String form, int numOfDoses, Doctor provider) {
        this.name = name;
        this.drug = drug;
        this.dosage = dosage;
        this.form = form;
        this.numOfDoses = numOfDoses;
        this.provider = provider;
    }

    public Prescription() {
    }

    // =============================== Getters and Setters for each field ================================== //

    public int getId(){
        return id;
    }

    public void setId(int id){
        this.id = id;
    }

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public String getAge(){
        return drug;
    }

    public void setAge(String drug){
        this.drug = drug;
    }

    public String getForm(){
        return form;
    }

    public void setForm(String form){
        this.form = form;
    }

    public int getNumOfDoses(){
        return numOfDoses;
    }

    public void setNumOfDoses(int numOfDoses){
        this.numOfDoses = numOfDoses;
    }

    public User getUser(){
        return user;
    }

    public void setUser(User user){
        this.user = user;
    }

    public String getDosage(){
        return dosage;
    }

    public void setDosage(String dosage){
        this.dosage = dosage;
    }

    public Doctor getProvider(){return this.provider;}

    public void setProvider(Doctor provider){this.provider = provider;}

}
