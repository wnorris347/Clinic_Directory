package CyHealth.Patients;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import CyHealth.Doctors.Doctor;
import CyHealth.Insurance.Insurance;
import CyHealth.Prescriptions.Prescription;
import CyHealth.Scheduling.Shift;
import CyHealth.UsersInfo.UserInfo;
import CyHealth.UsersInfo.UserType;
import CyHealth.Vitals.Vital;
import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.annotations.ApiModelProperty;
import org.hibernate.annotations.LazyCollection;
import org.hibernate.annotations.LazyCollectionOption;

/**
 *
 * @author Will Norris
 *
 */

@Entity
@DiscriminatorValue("patient")
public class Patient extends UserInfo {

    @OneToMany
    @LazyCollection(LazyCollectionOption.FALSE)
    private List<Prescription> prescriptions;

    @ManyToOne
    @JoinColumn(name="doctor_id")
    @JsonIgnore
    private Doctor doctor;

    @ApiModelProperty(notes = "address of patient",name="address",required=true)
    private String address;
    @ApiModelProperty(notes = "birthdate of userinfo",name="birthDate",required=true)
    private String birthDate;


    @OneToOne
    @JoinColumn(name="vitals_id")
    Vital vitals;

    @OneToOne
    @JoinColumn(name="insurance_id")
    Insurance insurance;

    public Patient(String firstName, String lastName, String email, String phoneNumber, String address, String ssn, String birthDate){
        super(firstName, lastName, email, phoneNumber, ssn, UserType.PATIENT);
        this.address = address;
        this.birthDate = birthDate;
        prescriptions = new ArrayList<>();
    }

    public Patient(){
        super(UserType.PATIENT);
        prescriptions = new ArrayList<>();
    }

    public void addPrescription(Prescription prescription){
        this.prescriptions.add(prescription);
    }

    public void setPrescriptions(List<Prescription> prescriptions){
        this.prescriptions = prescriptions;
    }

    public List<Prescription> getPrescriptions(){
        return prescriptions;
    }

    public void removePrescription(Prescription prescription){
        this.prescriptions.remove(prescription);
    }

    public Prescription findPrescriptionById(int id){
        if(!prescriptions.isEmpty()){
            for (Prescription prescription : prescriptions) {
                if (prescription.getId() == id) {
                    return prescription;
                }
            }
        }
        return null;
    }

    public Doctor getDoctor(){
        return doctor;
    }

    public void setDoctor(Doctor doctor){
        this.doctor = doctor;
    }

    public Vital getVitals() {return vitals;}

    public void setVitals(Vital vitals) {this.vitals = vitals;}

    public String getAddress(){return address;}

    public void setAddress(String address){this.address = address;}

    public String getBirthDate(){return birthDate;}

    public void setBirthDate(String birthDate){this.birthDate = birthDate;}

    public Insurance getInsurance(){
        return insurance;
    }

    public void setInsurance(Insurance insurance){
        this.insurance = insurance;
    }

    public void addShift(Shift shift){}
}
