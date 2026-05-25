package CyHealth.Vitals;

import CyHealth.Patients.Patient;
import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.annotations.ApiModelProperty;

import jakarta.persistence.*;

/**
 *
 * @author Will Norris
 *
 */

@Entity
public class Vital {
    @Id
    @GeneratedValue(strategy = GenerationType.TABLE)
    @ApiModelProperty(notes = "id of vitals",name="id",required=true)
    private int id;
    @ApiModelProperty(notes = "height in vitals",name="height",required=true)
    private double height;
    @ApiModelProperty(notes = "weight in vitals",name="weight",required=true)
    private double weight;
    @ApiModelProperty(notes = "blood pressure in vitals",name="bloodPressure",required=true)
    private int bloodPressure;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "patient_id")
    @JsonIgnore
    private Patient patient;


    public Vital(double height, double weight, int bloodPressure){
        this.height = height;
        this.weight = weight;
        this.bloodPressure = bloodPressure;
    }

    public Vital(){

    }

    public int getId(){
        return id;
    }

    public void setId(int id){
        this.id = id;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public void setBloodPressure(int bloodPressure) {
        this.bloodPressure = bloodPressure;
    }

    public double getHeight() {
        return height;
    }

    public double getWeight() {
        return weight;
    }

    public int getBloodPressure() {
        return bloodPressure;
    }

    public Patient getPatient(){
        return patient;
    }

    public void setPatient(Patient patient){
        this.patient = patient;
    }
}
