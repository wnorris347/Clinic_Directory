package CyHealth.Administrators;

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
@DiscriminatorValue("administrator")
public class Admin extends UserInfo{

    public Admin(String firstName, String lastName, String email, String phoneNumber, String ssn){
        super(firstName, lastName, email, phoneNumber, ssn, UserType.ADMIN);
        schedule = new ArrayList<>();
    }

    public Admin(){
        super(UserType.ADMIN);
        schedule = new ArrayList<>();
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
