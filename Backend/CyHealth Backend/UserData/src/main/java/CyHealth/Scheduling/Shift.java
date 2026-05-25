package CyHealth.Scheduling;

import CyHealth.UsersInfo.UserInfo;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 *
 * @author Will Norris
 *
 */

@Entity
public class Shift {
    @Id
    @GeneratedValue(strategy = GenerationType.TABLE)
    private int id;

    @ManyToOne
    @JoinColumn(name = "employee_id")
    private UserInfo employee;

    @Transient
    private int employeeId;
    private LocalDateTime startTime;
    private LocalDateTime endTime;

    public Shift(UserInfo employee, LocalDateTime startTime, LocalDateTime endTime, int employeeId){
        this.employee = employee;
        this.startTime = startTime;
        this.endTime = endTime;
        this.employeeId = employeeId;
    }

    public Shift(){}

    public int getId(){
        return id;
    }

    public void setId(int id){
        this.id = id;
    }

    public UserInfo getEmployee(){
        return employee;
    }

    public void setEmployee(UserInfo employee){
        this.employee = employee;
    }

    public LocalDateTime getStartTime(){
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime){
        this.startTime = startTime;
    }

    public LocalDateTime getEndTime(){
        return endTime;
    }

    public void setEndTime(LocalDateTime endTime){
        this.endTime = endTime;
    }

    public int getEmployeeId(){
        return employeeId;
    }

    public void setEmployeeId(int employeeId){
        this.employeeId = employeeId;
    }
}
