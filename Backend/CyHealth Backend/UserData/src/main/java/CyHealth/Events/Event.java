package CyHealth.Events;

import CyHealth.UsersInfo.UserInfo;
import com.fasterxml.jackson.annotation.JsonIgnore;
import org.hibernate.annotations.LazyCollection;
import org.hibernate.annotations.LazyCollectionOption;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.time.LocalTime;
import java.time.LocalDate;
import java.util.List;

/**
 *
 * @author Will Norris
 *
 */

@Entity
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.TABLE)
    private int id;

    @Transient
    private List<Integer> attendeeIds;

    private String name;
    private LocalDate date;
    private LocalTime time;
    private String location;
    private String description;
    private EventStatus eventStatus;

    @ManyToMany
    @LazyCollection(LazyCollectionOption.FALSE)
    private List<UserInfo> attendees;

    public Event(String name, LocalDate date, LocalTime time, String location, String description){
        this.name = name;
        this.date = date;
        this.time = time;
        this.location = location;
        this.description = description;
        attendees = new ArrayList<>();
        attendeeIds = new ArrayList<>();
    }

    public Event(){
        attendees = new ArrayList<>();
        attendeeIds = new ArrayList<>();
    }

    public int getId(){return id;}

    public void setId(int id){this.id = id;}

    public String getName(){
        return this.name;
    }

    public void setName(String name){
        this.name = name;
    }

    public LocalDate getDate(){
        return this.date;
    }

    public void setDate(LocalDate date){
        this.date = date;
    }

    public LocalTime getTime(){
        return this.time;
    }

    public void setTime(LocalTime time){
        this.time = time;
    }

    public String getLocation(){return location;}

    public void setLocation(String location){this.location = location;}

    public String getDescription(){
        return description;
    }

    public void setDescription(String description){
        this.description = description;
    }

    public List<UserInfo> getAttendees(){
        return attendees;
    }

    public void addAttendee(UserInfo attendee){
        attendees.add(attendee);
    }

    public void setAttendees(List<UserInfo> attendees){
        this.attendees = attendees;
    }

    public List<Integer> getAttendeeIds(){
        return attendeeIds;
    }

    public void addAttendeeId(Integer attendeeId){
        attendeeIds.add(attendeeId);
    }

    public void setAttendeeIds(List<Integer> attendeeIds){
        this.attendeeIds = attendeeIds;
    }

    public EventStatus getEventStatus(){
        return eventStatus;
    }

    public void setEventStatus(EventStatus eventStatus){this.eventStatus = eventStatus;}
}
