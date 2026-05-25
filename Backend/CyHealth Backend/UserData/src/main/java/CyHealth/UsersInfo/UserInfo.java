package CyHealth.UsersInfo;

import jakarta.persistence.*;

import CyHealth.Events.Event;
import CyHealth.Scheduling.Shift;
import com.fasterxml.jackson.annotation.JsonIgnore;
import CyHealth.Users.User;
import com.google.gson.annotations.Expose;
import io.swagger.annotations.ApiModelProperty;
import org.hibernate.annotations.LazyCollection;
import org.hibernate.annotations.LazyCollectionOption;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Eunchong Oh
 *
 */

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name="user_disc", discriminatorType = DiscriminatorType.STRING)
public abstract class UserInfo {

    /*
     * The annotation @ID marks the field below as the primary key for the table created by springboot
     * The @GeneratedValue generates a value if not already present, The strategy in this case is to start from 1 and increment for each table
     */
    @Id
    @GeneratedValue(strategy = GenerationType.TABLE)
    @ApiModelProperty(notes = "id of userinfo",name="id",required=true)
    protected int id;

    @ApiModelProperty(notes = "firstname of userinfo",name="firstName",required=true)
    protected String firstName;

    @ApiModelProperty(notes = "lastname of userinfo",name="lastName",required=true)
    protected String lastName;

    @ApiModelProperty(notes = "email of userinfo",name="email",required=true)
    protected String email;

    @ApiModelProperty(notes = "phone number of userinfo",name="phoneNumber",required=true)
    protected String phoneNumber;

    @ApiModelProperty(notes = "User's social security number")
    protected String ssn;

    @OneToMany
    @LazyCollection(LazyCollectionOption.FALSE)
    @JsonIgnore
    protected List<Shift> schedule;


    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "user_id")
    @JsonIgnore
    private User user;

    @ManyToMany
    @LazyCollection(LazyCollectionOption.FALSE)
    @JsonIgnore
    protected List<Event> events;

    protected UserType userType;

    public UserInfo(String firstName, String lastName, String email, String phoneNumber, String ssn, UserType type) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.userType = type;
        this.ssn = ssn;
        events = new ArrayList<>();
    }

    public UserInfo(UserType type) {
        this.userType = type;
        events = new ArrayList<>();
    }

    public UserInfo(){
        events = new ArrayList<>();
    }

    // =============================== Getters and Setters for each field ================================== //

    public int getId(){
        return id;
    }

    public void setId(int id){
        this.id = id;
    }

    public String getFirstName(){
        return firstName;
    }

    public void setFirstName(String firstName){
        this.firstName = firstName;
    }

    public String getLastName(){
        return lastName;
    }

    public void setLastName(String lastName){
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public User getUser(){
        return user;
    }

    public void setUser(User user){
        this.user = user;
    }

    public List<Event> getEvents(){
        return events;
    }

    public void addEvent(Event event){
        this.events.add(event);
    }

    public void setEvents(List<Event> events){
        this.events = events;
    }

    public void removeEvent(Event event){
        this.events.remove(event);
    }

    public UserType getUserType(){return userType;}

    public void setUserType(UserType type){userType = type;}

    public String getSsn(){return ssn;}

    public void setSsn(String ssn) {this.ssn = ssn;}

    public void addShift(){}

    public abstract void addShift(Shift shift);
}
