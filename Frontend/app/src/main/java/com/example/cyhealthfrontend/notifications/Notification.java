package com.example.cyhealthfrontend.notifications;

/**
 * @author normanb
 */
/**
 * Notification object
 */
public class Notification {
    /**
     * Two pieces of notification sent from backend
     */
    private String type, message;
    public Notification(String type, String message){
        setType(type);
        setMessage(message);
    }
    public void setType(String type){
        this.type = type;
    }
    public void setMessage(String message){
        this.message = message;
    }

    public String getType(){return type;}
    public String getMessage(){return message;}
}
