package CyHealth.Doctors;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

import CyHealth.Events.Event;
import CyHealth.Patients.Patient;
import CyHealth.Prescriptions.Prescription;
import CyHealth.Scheduling.Shift;
import CyHealth.UsersInfo.UserInfo;
import CyHealth.UsersInfo.UserType;
import com.fasterxml.jackson.annotation.JsonIgnore;
import org.hibernate.annotations.LazyCollection;
import org.hibernate.annotations.LazyCollectionOption;

/**
 *
 * @author Will Norris
 *
 */

@Entity
@DiscriminatorValue("doctor")
public class Doctor extends UserInfo{

    @OneToMany
    @LazyCollection(LazyCollectionOption.FALSE)
    private List<Patient> patients;

    public Doctor(String firstName, String lastName, String email, String phoneNumber, String ssn){
        super(firstName, lastName, email, phoneNumber, ssn, UserType.DOCTOR);
        patients = new ArrayList<>();
        schedule = new ArrayList<>();
    }

    public Doctor(){
        super(UserType.DOCTOR);
        patients = new ArrayList<>();
        schedule = new ArrayList<>();
    }

    public List<Patient> getPatients(){
        return patients;
    }

    public void setPatients(List<Patient> patients){
        this.patients = patients;
    }

    public void addPatient(Patient patient){
        this.patients.add(patient);
    }

    public void removePatient(Patient patient) {
        this.patients.remove(patient);
    }

    public Patient findPatientById(int id){
        if(!patients.isEmpty()){
            for (Patient patient : patients) {
                if (patient.getId() == id) {
                    return patient;
                }
            }
        }
        return null;
    }

    public List<Shift> getSchedule(){
        return schedule;
    }

    public void setSchedule(ArrayList<Shift> schedule){
        this.schedule = schedule;
    }

    @Override
    public void addShift(Shift shift){
        schedule.add(shift);
    }

}
