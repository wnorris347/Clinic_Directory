package CyHealth;

import CyHealth.Administrators.Admin;
import CyHealth.Doctors.Doctor;
import CyHealth.Main;
import CyHealth.Patients.Patient;
import CyHealth.Prescriptions.Prescription;
import CyHealth.Prescriptions.PrescriptionRepository;
import CyHealth.Receptionists.Receptionist;
import CyHealth.Scheduling.Shift;
import CyHealth.Users.User;
import CyHealth.UsersInfo.UserInfo;
import CyHealth.UsersInfo.UserInfoRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.junit4.SpringRunner;
import org.junit.Before;

import io.restassured.RestAssured;

import static org.junit.Assert.assertEquals;

@RunWith(SpringRunner.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class Testing {

    @LocalServerPort
    int port;

    @Autowired
    UserInfoRepository userInfoRepo;

    @Autowired
    PrescriptionRepository prescriptionRepo;

    @Before
    public void setUp() {
        RestAssured.port = port;
        RestAssured.baseURI = "http://localhost";
    }

    @Test
    public void testRecep() {
        Receptionist recep = new Receptionist("Jon", "Jones", "jon@gmail.com", "123-123-1234", "12345");

        ObjectMapper mapper = new ObjectMapper();

        String request = null;
        try {
            request = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(recep);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }

        Response response = RestAssured.given()
                .header("Content-type", "application/json")
                .and()
                .body(request)
                .when()
                .post("/receptionist")
                .then().extract().response();
        String message1 = response.getBody().asString();

        int id = userInfoRepo.findByLastNameIgnoreCase("Jones").getId();
        response = RestAssured.given()
                .pathParam("id", id)
                .contentType(ContentType.JSON)
                .when()
                .get("/receptionist/{id}")
                .then().extract().response();
        String getPhoneNumber = response.getBody().asString();

        recep.setId(id);
        recep.setLastName("Cena");

        request = null;
        try {
            request = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(recep);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }

        response = RestAssured.given().pathParam("id", id)
                .header("Content-type", "application/json")
                .and()
                .body(request)
                .when()
                .put("/receptionist/{id}")
                .then()
                .extract().response();
        String message2 = response.getBody().asString();

        response = RestAssured.given().pathParam("id", id)
                .header("Content-type", "application/json")
                .when().delete("/userInfo/{id}")
                .then().extract().response();
        int status = response.getStatusCode();

        response = RestAssured.given()
                .contentType(ContentType.JSON)
                .when()
                .get("/receptionist")
                .then().extract().response();
        int listStatus = response.getStatusCode();

        assertEquals("Failed to create test recep", "{\"message\": \"success\"}", message1);
        assertEquals("Failed to GET request properly", true, getPhoneNumber.contains("123-123-1234"));
        assertEquals("Failed to PUT request properly", true, message2.contains("Cena"));
        assertEquals("Failed to DELETE the test recep", 200, status);
        assertEquals("Failed to GET the recep list", 200, listStatus);
    }
    @Test
    public void testAdmin() {
        Admin admin = new Admin("Harry","Potter","hp@gmail","999-999-9999","987-654");

        ObjectMapper mapper = new ObjectMapper();

        String request = null;
        try {
            request = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(admin);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }

        Response response = RestAssured.given()
                .header("Content-type", "application/json")
                .and()
                .body(request)
                .when()
                .post("/admin")
                .then().extract().response();
        String message1 = response.getBody().asString();

        int id = userInfoRepo.findByLastNameIgnoreCase("Potter").getId();
        response = RestAssured.given()
                .pathParam("id", id)
                .contentType(ContentType.JSON)
                .when()
                .get("/admin/{id}")
                .then().extract().response();
        String getPhoneNumber = response.getBody().asString();

        admin.setId(id);
        admin.setLastName("Kane");

        request = null;
        try {
            request = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(admin);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }

        response = RestAssured.given().pathParam("id", id)
                .header("Content-type", "application/json")
                .and()
                .body(request)
                .when()
                .put("/admin/{id}")
                .then()
                .extract().response();
        String message2 = response.getBody().asString();

        response = RestAssured.given()
                .contentType(ContentType.JSON)
                .when()
                .get("/admin")
                .then().extract().response();
        String list = response.getBody().asString();

        response = RestAssured.given().pathParam("id", id)
                .header("Content-type", "application/json")
                .when().delete("/userInfo/{id}")
                .then().extract().response();
        int status = response.getStatusCode();

        assertEquals("Failed to create test admin", "{\"message\": \"success\"}", message1);
        assertEquals("Failed to GET request properly", true, getPhoneNumber.contains("999-999-9999"));
        assertEquals("Failed to PUT request properly", true, message2.contains("Kane"));
        assertEquals("Failed to get the list of admin", true, list.contains("Kane"));
        assertEquals("Failed to DELETE the test admin", 200, status);
    }

    @Test
    public void testPatient() throws JsonProcessingException {
        Patient pat = new Patient("Chris P.","Bacon","bacon@iastate.edu","515-735-6737","somewhere","000","12/31/2023");

        ObjectMapper mapper = new ObjectMapper();

        String request = null;
        try {
            request = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(pat);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }

        Response response = RestAssured.given()
                .header("Content-type", "application/json")
                .and()
                .body(request)
                .when()
                .post("/patient")
                .then().extract().response();
        String message1 = response.getBody().asString();

        int id = userInfoRepo.findByLastNameIgnoreCase("Bacon").getId();
        response = RestAssured.given()
                .pathParam("id", id)
                .contentType(ContentType.JSON)
                .when()
                .get("/patient/{id}")
                .then().extract().response();
        String getPhoneNumber = response.getBody().asString();

        pat.setId(id);
        pat.setLastName("Chicken");

        request = null;
        try {
            request = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(pat);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }

        response = RestAssured.given().pathParam("id", id)
                .header("Content-type", "application/json")
                .and()
                .body(request)
                .when()
                .put("/patient/{id}")
                .then()
                .extract().response();
        String message2 = response.getBody().asString();

        Prescription presc = new Prescription("Tranquilifyne","1L","capsule",1);
        request = null;
        try {
            request = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(presc);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }

        response = RestAssured.given()
                .header("Content-type", "application/json")
                .and()
                .body(request)
                .when()
                .post("/patient/{id}/prescription",id)
                .then().extract().response();
        String message3 = response.getBody().asString();

        int prescId = prescriptionRepo.findByDrugIgnoreCase("Tranquilifyne").getId();
        response = RestAssured.given()
                .pathParam("id",id)
                .pathParam("prescId",prescId)
                .contentType(ContentType.JSON)
                .when()
                .get("/patient/{id}/prescription/{prescId}")
                .then().extract().response();
        String getDrugName = response.getBody().asString();

        response = RestAssured.given().pathParam("id", prescId)
                .header("Content-type", "application/json")
                .when().delete("/prescription/{id}")
                .then().extract().response();
        int prescStatus = response.getStatusCode();

        response = RestAssured.given().pathParam("id", id)
                .header("Content-type", "application/json")
                .when().delete("/userInfo/{id}")
                .then().extract().response();
        int patientStatus = response.getStatusCode();

        response = RestAssured.given()
                .contentType(ContentType.JSON)
                .when()
                .get("/patient")
                .then().extract().response();
        int listStatus = response.getStatusCode();

        assertEquals("Failed to create test patient", "{\"message\": \"success\"}", message1);
        assertEquals("Failed to GET request properly", true, getPhoneNumber.contains("515-735-6737"));
        assertEquals("Failed to PUT request properly", true, message2.contains("Chicken"));
        assertEquals("Failed to create test prescription", "{\"message\": \"success\"}", message3);
        assertEquals("Failed to GET prescription", true, getDrugName.contains("Tranquilifyne"));
        assertEquals("Failed to DELETE the test prescription", 200, prescStatus);
        assertEquals("Failed to DELETE the test prescription", 200, patientStatus);
        assertEquals("Failed to get the list of patient", 200, listStatus);
    }

    @Test
    public void testDoctor() {
        Doctor doc = new Doctor("Kevin","Koh","kevin@gmail","999-111-1111","093-654");

        ObjectMapper mapper = new ObjectMapper();

        String request = null;
        try {
            request = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(doc);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }

        Response response = RestAssured.given()
                .header("Content-type", "application/json")
                .and()
                .body(request)
                .when()
                .post("/doctor")
                .then().extract().response();
        String message1 = response.getBody().asString();

        int id = userInfoRepo.findByLastNameIgnoreCase("Koh").getId();
        response = RestAssured.given()
                .pathParam("id", id)
                .contentType(ContentType.JSON)
                .when()
                .get("/doctor/{id}")
                .then().extract().response();
        String getPhoneNumber = response.getBody().asString();

        doc.setId(id);
        doc.setLastName("Kim");

        request = null;
        try {
            request = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(doc);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }

        response = RestAssured.given().pathParam("id", id)
                .header("Content-type", "application/json")
                .and()
                .body(request)
                .when()
                .put("/doctor/{id}")
                .then()
                .extract().response();
        String message2 = response.getBody().asString();

        Patient patient = new Patient("Eunchong","Ohhh","eoh@iastate.edu","515-515-9999","Earth","xxx","12/32/2000");
        request = null;
        try {
            request = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(patient);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }

        response = RestAssured.given()
                .header("Content-type", "application/json")
                .and()
                .body(request)
                .when()
                .post("/doctor/{id}/patient",id)
                .then().extract().response();
        String message3 = response.getBody().asString();

        int patientId = userInfoRepo.findByLastNameIgnoreCase("Ohhh").getId();
        response = RestAssured.given()
                .pathParam("docId",id)
                .pathParam("patientId",patientId)
                .contentType(ContentType.JSON)
                .when()
                .get("/doctor/{docId}/patient/{patientId}")
                .then().extract().response();
        String getPatientName = response.getBody().asString();

        response = RestAssured.given()
                .pathParam("doctorId", id)
                .pathParam("patientId", patientId)
                .header("Content-type", "application/json")
                .when().delete("/doctor/{doctorId}/patient/{patientId}")
                .then().extract().response();
        int unassignStatus = response.getStatusCode();

        response = RestAssured.given().pathParam("id", patientId)
                .header("Content-type", "application/json")
                .when().delete("/userInfo/{id}")
                .then().extract().response();
        int patientStatus = response.getStatusCode();

        response = RestAssured.given().pathParam("id", id)
                .header("Content-type", "application/json")
                .when().delete("/userInfo/{id}")
                .then().extract().response();
        int doctorStatus = response.getStatusCode();

        response = RestAssured.given()
                .contentType(ContentType.JSON)
                .when()
                .get("/doctor")
                .then().extract().response();
        int listStatus = response.getStatusCode();

        assertEquals("Failed to create test doctor", "{\"message\": \"success\"}", message1);
        assertEquals("Failed to GET request properly", true, getPhoneNumber.contains("999-111-1111"));
        assertEquals("Failed to PUT request properly", true, message2.contains("Kim"));
        assertEquals("Failed to assign patient to doctor", "{\"message\": \"success\"}", message3);
        assertEquals("Failed to GET patient name from doctor", true, getPatientName.contains("Ohh"));
        assertEquals("Failed to unassign the patient from doctor", 200, unassignStatus);
        assertEquals("Failed to DELETE the patient", 200, patientStatus);
        assertEquals("Failed to DELETE the doctor", 200, doctorStatus);
        assertEquals("Failed to get the list of doctor", 200, listStatus);
    }
}
