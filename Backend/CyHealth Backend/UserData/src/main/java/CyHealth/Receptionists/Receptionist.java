package CyHealth.Receptionists;

import CyHealth.Scheduling.Shift;
import CyHealth.UsersInfo.UserInfo;
import CyHealth.UsersInfo.UserType;
import com.fasterxml.jackson.annotation.JsonIgnore;
import org.hibernate.annotations.LazyCollection;
import org.hibernate.annotations.LazyCollectionOption;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Will Norris
 *
 */

@Entity
@DiscriminatorValue("receptionist")
public class Receptionist extends UserInfo {

    public Receptionist(String firstName, String lastName, String email, String phoneNumber, String ssn){
        super(firstName, lastName, email, phoneNumber, ssn, UserType.RECEPTIONIST);
        schedule = new ArrayList<>();
    }

    public Receptionist(){
        super(UserType.RECEPTIONIST);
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
