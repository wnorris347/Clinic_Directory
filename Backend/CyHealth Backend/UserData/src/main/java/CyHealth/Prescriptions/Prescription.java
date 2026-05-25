package CyHealth.Prescriptions;

import jakarta.persistence.*;

import CyHealth.Patients.Patient;
import CyHealth.UsersInfo.UserInfo;
import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.annotations.ApiModelProperty;

/**
 *
 * @author Will Norris
 *
 */

@Entity
public class Prescription {
    @Id
    @GeneratedValue(strategy = GenerationType.TABLE)
    @ApiModelProperty(notes = "id of prescription",name="id",required=true)
    private int id;
    @ApiModelProperty(notes = "drug of prescription",name="drug",required=true)
    private String drug;
    @ApiModelProperty(notes = "dosage of prescription",name="dosage",required=true)
    private String dosage;
    @ApiModelProperty(notes = "form of prescription(Ointment, tablets, capsules, etc.)",name="form",required=true)
    private String form;    //Ointment, tablets, capsules, etc.
    @ApiModelProperty(notes = "number of doses of prescription",name="numDoses",required=true)
    private int numDoses;
    @ApiModelProperty(notes = "to check if refill is needed",name="needRefill",required=true)
    private Boolean needRefill;


    @ManyToOne
    @JoinColumn(name="patient_id")
    @JsonIgnore
    Patient patient;

    public Prescription(String drug, String dosage, String form, int numDoses){
        this.drug = drug;
        this.dosage = dosage;
        this.form = form;
        this.numDoses = numDoses;
        this.needRefill = false;
    }

    public Prescription(){
        this.needRefill = false;
    }

    public int getId(){
        return id;
    }

    public void setId(int id){
        this.id = id;
    }

    public String getDrug(){
        return drug;
    }

    public void setDrug(String drug){
        this.drug = drug;
    }

    public String getDosage(){
        return dosage;
    }

    public void setDosage(String dosage){
        this.dosage = dosage;
    }

    public String getForm(){
        return form;
    }

    public void setForm(String form){
        this.form = form;
    }

    public int getNumDoses(){
        return numDoses;
    }

    public void setNumDoses(int numDoses){
        this.numDoses = numDoses;
    }

    public Patient getPatient(){
        return (Patient) patient;
    }

    public void setPatient(Patient patient){
        this.patient = patient;
    }

    public Boolean getNeedRefill(){
        return needRefill;
    }

    public void setNeedRefill(boolean needRefill){
        this.needRefill = needRefill;
    }
}
