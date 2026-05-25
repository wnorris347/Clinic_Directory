package com.example.em_demo_2.utils;

public class Const {

    //Server URL:
    public static final String SERVER_URL = "http:coms-309-068.class.las.iastate.edu:8080";

    //User profile requests:
    public static String URL_GET_USERS = SERVER_URL + "/user";
    public static String URL_GET_USER = SERVER_URL + "/users/%s";                               //user ID
    public static String URL_POST_USER = SERVER_URL + "/user";
    public static String URL_PUT_USER_INFO = SERVER_URL + "/users/%s";                          //user ID

    //Prescription requests:
    public static String URL_GET_USER_PRESCS_ARRAY = SERVER_URL + "/users/%s/prescription";     //user ID
    public static String URL_GET_USER_PRESC = SERVER_URL + "/users/%s/prescriptions/%s";        //user ID, prescription ID
    public static String URL_POST_PRESC = SERVER_URL + "/users/%s/prescription";                //user ID
    public static String URL_PUT_PRESC_INFO = SERVER_URL + "/users/%s/prescription";            //user ID
}
