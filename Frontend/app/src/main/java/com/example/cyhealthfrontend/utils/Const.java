package com.example.cyhealthfrontend.utils;

/**
 *
 * Class containing URLs utilized throughout the app for Server communication.
 *
 */
public class Const {

    /**
     * HTTP URL for communication with the Server.
     */
    public static final String SERVER_URL = "http://coms-309-068.class.las.iastate.edu:8080";
    /**
     * WebSocket URL for communication with the Server.
     */
    public static final String SERVER_WS = "ws://coms-309-068.class.las.iastate.edu:8080";


    // User URLs:
    /**
     * HTTP URL to GET all Users.
     */
    public static String URL_GET_USERS = SERVER_URL + "/users";
    /**
     * HTTP URL to GET User of a specific ID.
     */
    public static String URL_GET_USER = SERVER_URL + "/users/%s";   //user ID
    /**
     * HTTP URL to POST a User.
     */
    public static String URL_POST_USER = SERVER_URL + "/user";
    /**
     * HTTP URL to PUT User data.
     */
    public static String URL_PUT_USER_INFO = SERVER_URL + "/users/%s";  //user ID
    /**
     * HTTP URL to GET all Patients.
     */
    public static String URL_GET_PATIENTS = SERVER_URL + "/patient";
    /**
     * HTTP URL to GET a specific Patient.
     */
    public static String URL_GET_PATIENT = SERVER_URL + "/patient/%s";  //user ID
    /**
     * HTTP URL to POST a Patient.
     */
    public static String URL_POST_PATIENT = SERVER_URL + "/patient";
    /**
     * HTTP URL to PUT Patient data.
     */
    public static String URL_PUT_PATIENT_INFO = SERVER_URL + "/patients/%s";    //user ID


    //Patient Vitals Request
    public static String URL_GET_PATIENT_VITALS = SERVER_URL + "/vital";


    //Prescription requests:
    /**
     * HTTP URL to GET all Prescriptions for a specific Patient.
     */
    public static String URL_GET_USER_PRESCS_ARRAY = URL_GET_PATIENT + "/prescription";
    /**
     * HTTP URL to POST a Prescription for the Patient.
     */
    public static String URL_POST_PRESC = URL_GET_USER_PRESCS_ARRAY;    //user ID


    //Calendar requests:
    /**
     * WebSocket URL to GET all appointments.
     */
    public static String URL_GET_EVENTS_ARRAY = SERVER_URL + "/allEvents";
    /**
     * WebSocket URL to continuously GET all Events for a Patient.
     */
    public static String URL_WS_GET_EVENTS_ARRAY = SERVER_WS + "/patient/%s/events";


    // Notifications:
    /**
     * WebSocket URL to continuously GET user notifications
     */
    public static String URL_WS_GET_USER_NOTIFICATIONS = SERVER_WS + "/users/%s/notify";

    /**
     * WebSocket URL to POST user notifications
     */
    public static String URL_WS_POST_USER_NOTIFICATIONS = SERVER_WS + "/users/%s/notifications";
    public static String URL_HTTP_PUT_EVENT_APPROVAL = SERVER_URL + "/event/%s";


    // Scheduling:
    /**
     * WebSocket URL to GET user schedule, for doctors and receptionists only
     */
    //public static String URL_WS_GET_USER_SCHEDULE = SERVER_WS + "/users/%s/shifts"; //not real, fake
    /**
     * WebSocket URL to GET all user shifts, for admin only
     */
    public static String URL_WS_GET_SCHEDULES = SERVER_WS + "/schedule/%s";

    // Diagnoses:
    /**
     * HTTP URL to GET the Diagnoses of a Patient.
     */
    public static String URL_GET_DIAGNOSES = URL_GET_PATIENT + "/diagnoses";
    /**
     * HTTP URL to POST a Diagnosis of a Patient.
     */
    public static String URL_POST_DIAGNOSIS = URL_GET_PATIENT + "/diagnoses";

    // Test Results:
    /**
     * WebSocket URL to GET all Test Results for a Patient.
     */
    public static String URL_WS_GET_TEST_RESULTS = SERVER_WS + "/patient/%s/results";
    /**
     * WebSocket URL to POST a Test Result for a Patient.
     */
    public static String URL_WS_POST_TEST_RESULTS = SERVER_WS + "/patient/%s/results";

    // Medical History:
    /**
     * HTTP URL to GET the Medical History for a Patient.
     */
    public static String URL_GET_HISTORY = URL_GET_PATIENT + "/history";
    /**
     * HTTP URL to POST the Medical History of a Patient.
     */
    public static String URL_POST_HISTORY = URL_GET_PATIENT + "/history";
    /**
     * HTTP URL to PUT info in a specific Medical History object of a Patient.
     */
    public static String URL_PUT_HISTORY = URL_GET_PATIENT + "/history/%2s";
}