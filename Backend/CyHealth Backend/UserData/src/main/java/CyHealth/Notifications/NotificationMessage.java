package CyHealth.Notifications;

import CyHealth.Events.Event;
import CyHealth.Users.User;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;

/**
 *
 * @author Will Norris
 *
 */

@Entity
public class NotificationMessage {

    @Id
    @GeneratedValue(strategy = GenerationType.TABLE)
    private int id;
    private String type;
    private String message;

    @ManyToOne
    @JoinColumn(name = "user_id")
    @JsonIgnore
    private User user;

    public NotificationMessage(String type, String message) {
        this.type = type;
        this.message = message;
    }
    public NotificationMessage(){

    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
