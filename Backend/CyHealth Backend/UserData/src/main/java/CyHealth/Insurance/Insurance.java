package CyHealth.Insurance;

import CyHealth.Patients.Patient;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Will Norris
 *
 */

@Entity
public class Insurance {
    @Id
    @GeneratedValue(strategy = GenerationType.TABLE)
    private int id;

    private long policyNo;
    private ArrayList<String> dependents;
    private String policyHolder;
    private String provider;

    @OneToOne
    @JoinColumn(name="patient_id")
    @JsonIgnore
    Patient patient;

    public Insurance(long policyNo, ArrayList<String> dependents, String policyHolder, String provider, Patient patient){
        this.policyNo = policyNo;
        this.dependents = dependents;
        this.policyHolder = policyHolder;
        this.provider = provider;
        this.patient = patient;
    }

    public Insurance(){

    }

    public int getId(){
        return id;
    }

    public void setId(int id){
        this.id = id;
    }

    public long getPolicyNo(){
        return policyNo;
    }

    public void setPolicyNo(long policyNo){
        this.policyNo = policyNo;
    }

    public ArrayList<String> getDependents(){
        return dependents;
    }

    public void setDependents(ArrayList<String> dependents){
        this.dependents = dependents;
    }

    public void addDependent(String dependent){
        dependents.add(dependent);
    }

    public String getPolicyHolder(){
        return policyHolder;
    }

    public void setPolicyHolder(String policyHolder){
        this.policyHolder = policyHolder;
    }

    public String getProvider(){
        return provider;
    }

    public void setProvider(String provider){
        this.provider = provider;
    }

    public Patient getPatient(){
        return patient;
    }

    public void setPatient(Patient patient){
        this.patient = patient;
    }
}
