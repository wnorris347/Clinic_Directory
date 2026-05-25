package CyHealth;

import CyHealth.Insurance.Insurance;
import CyHealth.Insurance.InsuranceRepository;
import CyHealth.Patients.Patient;
import CyHealth.Prescriptions.Prescription;
import CyHealth.Prescriptions.PrescriptionRepository;
import CyHealth.Users.User;
import CyHealth.Users.UserRepository;
import CyHealth.UsersInfo.UserInfoRepository;
import CyHealth.Vitals.Vital;
import CyHealth.Vitals.VitalRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.RestAssured;
import io.restassured.RestAssured.*;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.json.JSONObject;
import org.json.*;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.ArrayList;

import static org.springframework.test.util.AssertionErrors.assertEquals;

@RunWith(SpringRunner.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class ControllerTests {

    @LocalServerPort
    int port;

    @Autowired
    UserRepository userRepo;

    @Autowired
    PrescriptionRepository prescriptionRepo;

    @Autowired
    UserInfoRepository userInfoRepo;

    @Autowired
    InsuranceRepository insuranceRepo;

    @Autowired
    VitalRepository vitalsRepository;

    @Before
    public void setUp(){
        RestAssured.baseURI = "http://localhost";
        RestAssured.port = port;
    }

    @Test
    public void userRequests(){
        User test = new User("testUser", "testPass");

        ObjectMapper mapper = new ObjectMapper();

        String request = null;
        try {
            request = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(test);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }

        Response response = RestAssured.given()
                        .header("Content-type", "application/json")
                        .and()
                        .body(request)
                        .when()
                        .post("/users")
                        .then().extract().response();
        String postMessage = response.getBody().asString();

        assertEquals("failure - failed to create testing user", "{\"message\":\"success\"}", postMessage);

        int id = userRepo.findByPasswordIgnoreCase("testPass").getId();
        response = RestAssured.given().pathParam("user_id", id)
                .contentType(ContentType.JSON).when().get("/users/{user_id}").then().extract().response();
        String getPassword = response.getBody().asString();

        assertEquals("failure - GET request returned incorrect password", true, getPassword.contains("testPass"));

        test.setId(id);
        test.setUsername("junkUser");
        test.setPassword("pw0987");

        request = null;
        try {
            request = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(test);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }

        response = RestAssured.given().pathParam("user_id", id)
                .header("Content-type", "application/json")
                .and()
                .body(request)
                .when()
                .put("/users/{user_id}")
                .then()
                .extract().response();
        String putResponse = response.getBody().asString();

        assertEquals("failure - PUT request has incorrect output", true, putResponse.contains("pw0987"));

        Patient patient = new Patient("Test", "Patient", "testpatient@gmail.com", "013-205-9124", "1234 Main Street", "024-25-2627", "01-01-1970");

        request = null;
        try {
            request = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(patient);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }

        response = RestAssured.given().pathParam("user_id", id)
                .header("Content-type", "application/json")
                .and()
                .body(request)
                .when()
                .post("user/{user_id}/patient")
                .then()
                .extract().response();
        String createResponse = response.getBody().asString();

        assertEquals("failure - failed to create new patient data for user", "{\"message\":\"success\"}", createResponse);

        response = RestAssured.given().pathParam("user_id", id)
                .contentType(ContentType.JSON).when().get("/users/{user_id}").then().extract().response();
        String checkPut = response.getBody().asString();

        assertEquals("failure - PUT request does not properly update fields", true, (checkPut.contains("junkUser") && checkPut.contains("pw0987")));
        assertEquals("failure - patient data was not properly added to user", true, checkPut.contains("\"prescriptions\":"));

        RestAssured.given().pathParam("user_id", id)
                .header("Content-type", "application/json")
                .when()
                .put("/users/{user_id}/userInfo")
                .then()
                .extract().response();

        int info_id = userInfoRepo.findByPhoneNumberIgnoreCase("013-205-9124").getId();

        response = RestAssured.given().pathParam("user_id", id)
                .contentType(ContentType.JSON).when().get("/users/{user_id}").then().extract().response();
        String checkIfUnassigned = response.getBody().asString();

        assertEquals("failure - userInfo was not properly unassigned", true, checkIfUnassigned.contains("\"userInfo\":null"));

        RestAssured.given().pathParam("user_id", id).pathParam("info_id", info_id)
                .header("Content-type", "application/json")
                .when()
                .put("/users/{user_id}/userInfo/{info_id}");

        response = RestAssured.given().pathParam("user_id", id)
                .contentType(ContentType.JSON).when().get("/users/{user_id}").then().extract().response();
        String checkReassign = response.getBody().asString();

        assertEquals("failure - userInfo was not properly reassigned", true, checkReassign.contains("\"prescriptions\":"));

        response = RestAssured.given().pathParam("info_id", info_id)
                .header("Content-type", "application/json").when().delete("/userInfo/{info_id}").then().extract().response();
        int deleteStatusCode = response.getStatusCode();

        assertEquals("failure - incorrect UserInfo DELETE status code", 200, deleteStatusCode);

        response = RestAssured.given().pathParam("user_id", id)
                        .header("Content-type", "application/json").when().delete("/users/{user_id}").then().extract().response();
        deleteStatusCode = response.getStatusCode();

        assertEquals("failure - incorrect User DELETE status code", 200, deleteStatusCode);

        response = RestAssured.given()
                .contentType(ContentType.JSON).when().get("/users").then().extract().response();
        String checkIfGone = response.getBody().asString();

        assertEquals("failure - delete did not properly clear repository", false, (checkIfGone.contains("pw0987")));

    }

    @Test
    public void prescriptionRequests(){
        Prescription test = new Prescription("Tylenol", "10mg", "pill", 40);


        ObjectMapper mapper = new ObjectMapper();


        String request = null;
        try {
            request = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(test);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }


        Response response = RestAssured.given()
                .header("Content-type", "application/json")
                .and()
                .body(request)
                .when()
                .post("/prescription")
                .then().extract().response();
        String postMessage = response.getBody().asString();

        assertEquals("failure - failed to create testing prescription", "{\"message\": \"success\"}", postMessage);


        int id = prescriptionRepo.findByDrugIgnoreCase("Tylenol").getId();
        response = RestAssured.given().pathParam("script_id", id)
                .contentType(ContentType.JSON).when().get("/prescription/{script_id}").then().extract().response();
        String postCheck = response.getBody().asString();

        assertEquals("failure - GET request returned incorrect prescription", true, postCheck.contains("Tylenol"));


        test.setId(id);
        test.setDrug("putTest");
        test.setDosage("50mg");
        test.setForm("capsule");
        test.setNumDoses(25);


        request = null;
        try {
            request = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(test);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }


        response = RestAssured.given().pathParam("script_id", id)
                .header("Content-type", "application/json")
                .and()
                .body(request)
                .when()
                .put("/prescription/{script_id}")
                .then()
                .extract().response();
        String putResponse = response.getBody().asString();

        assertEquals("failure - PUT request has incorrect output", true, putResponse.contains("putTest"));


        response = RestAssured.given().pathParam("script_id", id)
                .contentType(ContentType.JSON).when().get("/prescription/{script_id}").then().extract().response();
        String checkPut = response.getBody().asString();

        assertEquals("failure - PUT request does not properly update fields", true, (checkPut.contains("putTest") && checkPut.contains("capsule")));

        RestAssured.given().pathParam("script_id", id)
                .header("Content-type", "application/json")
                .when()
                .put("patient/12/prescription/{script_id}")
                .then()
                .extract().response();

        response = RestAssured.given()
                .header("Content-type", "application/json")
                .when()
                .get("patient/12")
                .then()
                .extract().response();
        String checkPatient = response.getBody().asString();

        assertEquals("failed - Patient was not assigned prescription", true, checkPatient.toLowerCase().contains("puttest"));


        response = RestAssured.given().pathParam("script_id", id)
                .header("Content-type", "application/json").when().delete("/prescription/{script_id}").then().extract().response();
        int deleteStatusCode = response.getStatusCode();

        assertEquals("failure - incorrect DELETE status code", 200, deleteStatusCode);

        response = RestAssured.given()
                .contentType(ContentType.JSON).when().get("/prescription").then().extract().response();
        String checkIfGone = response.getBody().asString();

        assertEquals("failure - delete did not properly clear repository", false, (checkIfGone.contains("putTest")));
    }

    @Test
    public void insuranceTests(){
        Insurance test = new Insurance(123456789, new ArrayList<>(), "John Doe", "United Way", null);

        test.addDependent("Jane Doe");
        test.addDependent("Jim Doe");

        ObjectMapper mapper = new ObjectMapper();

        String request = null;
        try {
            request = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(test);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }

        Response response = RestAssured.given()
                .header("Content-type", "application/json")
                .and()
                .body(request)
                .when()
                .post("/insurance")
                .then().extract().response();
        String postResponse = response.getBody().asString();

        assertEquals("failure - failed to create new insurance instance", "{\"message\":\"success\"}", postResponse);

        int id = insuranceRepo.findByPolicyNo(123456789).getId();

        response = RestAssured.given().pathParam("insurance_id", id)
                .header("Content-type", "application/json")
                .when()
                .get("insurance/{insurance_id}")
                .then()
                .extract().response();
        Insurance testResult = null;
        try {
            testResult = mapper.readValue(response.getBody().asString(), Insurance.class);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }

        assertEquals("failure - insurance instance was not properly uploaded to the database", true, testResult.getPolicyNo() == 123456789 && testResult.getPolicyHolder().equals("John Doe") && testResult.getDependents().size() == 2);

        test.setId(id);
        test.setPolicyHolder("Test case");
        test.setPolicyNo(987654321);
        test.setProvider("Blue Cross Blue Shield");
        test.setDependents(new ArrayList<>());

        request = null;
        try {
            request = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(test);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }

        RestAssured.given().pathParam("insurance_id", id)
                .header("Content-type", "application/json")
                .and()
                .body(request)
                .when()
                .put("insurance/{insurance_id}")
                .then()
                .extract().response();

        response = RestAssured.given().pathParam("insurance_id", id)
                .header("Content-type", "application/json")
                .when()
                .get("insurance/{insurance_id}")
                .then()
                .extract().response();
        testResult = null;
        try {
            testResult = mapper.readValue(response.getBody().asString(), Insurance.class);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }

        assertEquals("failure - insurance instance was not properly updated in the database by PUT request", true, testResult.getPolicyNo() == 987654321 && testResult.getPolicyHolder().equals("Test case") && testResult.getDependents().isEmpty());

        RestAssured.given().pathParam("insurance_id", id)
                .header("Content-type", "application/json")
                .when()
                .put("insurance/{insurance_id}/12")
                .then()
                .extract().response();

        response = RestAssured.given()
                .header("Content-type", "application/json")
                .when()
                .get("patient/12")
                .then()
                .extract().response();
        String checkPatient = response.getBody().asString();

        assertEquals("failure - insurance was not added to patient profile", true, checkPatient.contains("\"policyNo\":987654321"));

        response = RestAssured.given().pathParam("insurance_id", id)
                .header("Content-type", "application/json")
                .when()
                .delete("/insurance/{insurance_id}")
                .then()
                .extract().response();
        String deleteCheck = response.getBody().asString();

        assertEquals("failure - failed to DELETE insurance instance from database", "{\"message\":\"success\"}", deleteCheck);

        response = RestAssured.given()
                .header("Content-type", "application/json")
                .when()
                .get("/insurance")
                .then()
                .extract().response();
        String checkIfCleared = response.getBody().asString();

        assertEquals("failure - DELETE failed to properly clear repository", false, checkIfCleared.contains("Test case"));
    }

    @Test
    public void vitalsTest(){
        Vital vitals = new Vital(73, 185, 130);

        ObjectMapper mapper = new ObjectMapper();

        String request = null;
        try {
            request = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(vitals);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }

        Response response = RestAssured.given()
                .header("Content-type", "application/json")
                .and()
                .body(request)
                .when()
                .post("/vital")
                .then().extract().response();
        String postResponse = response.getBody().asString();

        assertEquals("failure - failed to create new vitals object in database", "{\"message\":\"success\"}", postResponse);

        int id = vitalsRepository.findByHeightAndWeight(73, 185).getId();

        vitals.setId(id);

        request = null;
        try {
            request = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(vitals);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }

        response = RestAssured.given().pathParam("vitals_id", id)
                .header("Content-type", "application/json")
                .when()
                .get("vital/{vitals_id}")
                .then().extract().response();
        String getResponse = response.getBody().asString();

        assertEquals("failure - GET request did not return correct vitals", true, getResponse.contains("\"height\":73.0,\"weight\":185.0,"));

        vitals.setHeight(79);
        vitals.setWeight(250);
        vitals.setBloodPressure(3);

        request = null;
        try {
            request = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(vitals);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }

        RestAssured.given().pathParam("vitals_id", id)
                .header("Content-type", "application/json")
                .and()
                .body(request)
                .when()
                .put("vital/{vitals_id}")
                .then().extract().response();

        response = RestAssured.given().pathParam("vitals_id", id)
                .header("Content-type", "application/json")
                .when()
                .get("vital/{vitals_id}")
                .then().extract().response();
        String checkIfUpdated = response.getBody().asString();

        assertEquals("failed - PUT request does not properly update object in database", true, checkIfUpdated.contains("\"height\":79.0,\"weight\":250.0,"));

        Patient patient = new Patient("Test", "Patient", "testpatient@gmail.com", "013-205-9124", "1234 Main Street", "024-25-2627", "01-01-1970");
        request = null;
        try {
            request = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(patient);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }

        RestAssured.given()
                .header("Content-type", "application/json")
                .and()
                .body(request)
                .when()
                .post("/patient");

        int patientId = userInfoRepo.findByPhoneNumberIgnoreCase("013-205-9124").getId();
        RestAssured.given().pathParam("vitals_id", id).pathParam("patient_id", patientId)
                .header("Content-type", "application/json")
                .when()
                .put("/vital/{vitals_id}/{patient_id}");

        response = RestAssured.given().pathParam("patient_id", patientId)
                .header("Content-type", "application/json")
                .when()
                .get("/patient/{patient_id}")
                .then().extract().response();
        String checkIfAssigned = response.getBody().asString();

        assertEquals("failed - vitals instance was not assigned to patient", true, checkIfAssigned.contains("\"height\":79.0,\"weight\":250.0,"));

        response = RestAssured.given().pathParam("vitals_id", id)
                .header("Content-type", "application/json")
                .when()
                .delete("vital/{vitals_id}")
                .then().extract().response();
        String deleteResponse = response.getBody().asString();

        assertEquals("failure - DELETE request failed", "{\"message\":\"success\"}", deleteResponse);

        RestAssured.given().pathParam("patient_id", patientId)
                .header("Content-type", "application/json")
                .when()
                .delete("/userInfo/{patient_id}");

        response = RestAssured.given()
                .header("Content-type", "application/json")
                .when()
                .get("/vital")
                .then().extract().response();
        String checkIfCleared = response.getBody().asString();

        assertEquals("failure - DELETE request did not properly delete vital", false, checkIfCleared.contains(request));
    }
}
