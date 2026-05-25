package CyHealth.Users;

import jakarta.persistence.*;

import CyHealth.Notifications.NotificationMessage;
import CyHealth.UsersInfo.UserInfo;
import io.swagger.annotations.ApiModelProperty;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Eunchong Oh
 *
 */

@Entity
public class User {


    @Id
    @GeneratedValue(strategy = GenerationType.TABLE)
    @ApiModelProperty(notes = "id of user",name="id",required=true)
    private int id;
    @ApiModelProperty(notes = "username of user",name="username",required=true)
    private String username;
    @ApiModelProperty(notes = "password of user",name="password",required=true)
    private String password;


    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "userInfo_id")
    private UserInfo userInfo;

    @OneToMany(fetch = FetchType.EAGER)
    @JoinColumn(name = "notificationMessage_id")
    private List<NotificationMessage> notificationMessageList;

    public User(String username, String password) {
        this.username = username;
        this.password = password;
        notificationMessageList = new ArrayList<>();
    }

    public User() {
        notificationMessageList = new ArrayList<>();
    }

    // =============================== Getters and Setters for each field ================================== //

    public int getId(){
        return id;
    }

    public void setId(int id){
        this.id = id;
    }

    public String getUsername(){
        return username;
    }

    public void setUsername(String username){
        this.username = username;
    }

    public String getPassword(){
        return password;
    }

    public void setPassword(String password){
        this.password = password;
    }

    public UserInfo getUserInfo(){
        return userInfo;
    }

    public void setUserInfo(UserInfo userInfo){
        this.userInfo = userInfo;
    }

    public void setNotificationMessageList(List<NotificationMessage> notificationMessageList) {
        this.notificationMessageList = notificationMessageList;
    }

    public List<NotificationMessage> getNotificationMessageList() {
        return notificationMessageList;
    }

    public void addNotificationMessage(NotificationMessage msg){
        this.notificationMessageList.add(msg);
    }
}
