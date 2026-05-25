package com.example.cyhealthfrontend.users;

/**
 * @author normanb
 */
/**
 * Constructor for a user object
 */
public class User {
    private String username, password, userType;

    /**
     *
     * @param username the username login credential for the user
     * @param password the password login credential for the user
     * @param userType the account type associated with the user
     */
    public User(String username, String password, String userType){
        setUsername(username);
        setPassword(password);
        setUserType(userType);
    }


    public String getUsername() {
        return username;
    }

    public String getPassword(){
        return password;
    }
    public String getUserType(){ return userType;}

    public void setUserType(String userType){ this.userType = userType; }

    public void setPassword(String password){
        this.password = password;
    }

    public void setUsername(String username){
        this.username = username;
    }
}
