package CyHealth.Patients;

import CyHealth.Doctors.Doctor;
import CyHealth.Prescriptions.PrescriptionRepository;
import CyHealth.UsersInfo.UserInfo;
import CyHealth.UsersInfo.UserInfoRepository;
import CyHealth.UsersInfo.UserType;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

import CyHealth.Prescriptions.Prescription;

/**
 *
 * @author Will Norris
 *
 */

@Api(value = "PatientController", description = "REST Apis related to patient entities, providing endpoints for retrieval, creation, updating, and handling prescriptions")
@RestController
public class PatientController {

    @Autowired
    UserInfoRepository userInfoRepository;

    @Autowired
    PrescriptionRepository prescriptionRepository;

    private String success = "{\"message\": \"success\"}";
    private String failure = "{\"message\": \"failure\"}";

    @ApiOperation(value = "Get list of Patients in the System", response = Patient.class)
    @GetMapping(path = "/patient")
    Iterable<Patient> getAllPatients(){
        ArrayList<Patient> result = new ArrayList<>();
        List<UserInfo> users = userInfoRepository.findAll();
        for (UserInfo user : users) {
            if (user.getUserType() == UserType.PATIENT) {
                result.add((Patient) user);
            }
        }
        return result;
    }

    @ApiOperation(value = "Get a specific patient by id", response = Patient.class)
    @GetMapping(path = "/patient/{id}")
    Patient getPatientById(@PathVariable int id){
        if(userInfoRepository.findById(id).getUserType() == UserType.PATIENT){
            return (Patient) userInfoRepository.findById(id);
        }
        return null;
    }

    @ApiOperation(value = "Create a patient in the System")
    @PostMapping(path = "/patient")
    String createPatient(@RequestBody Patient patient){
        if(patient == null || patient.getUserType() != UserType.PATIENT){
            return failure;
        }
        userInfoRepository.save(patient);
        return success;
    }

    @ApiOperation(value = "Update specific patient by id")
    @PutMapping(path = "/patient/{id}")
    Patient updatePatient(@PathVariable int id, @RequestBody Patient request){
        Patient patient = (Patient) userInfoRepository.findById(id);
        if(patient == null || patient.getUserType() != UserType.PATIENT){
            return null;
        }
        userInfoRepository.save(request);
        return (Patient) userInfoRepository.findById(id);
    }

    @ApiOperation(value = "Get a list of prescriptions of a specific patient by id")
    @GetMapping(path = "/patient/{id}/prescription")
    List<Prescription> getPatientPrescriptions(@PathVariable int id){
        if(userInfoRepository.findById(id).getUserType() == UserType.PATIENT) {
            return ((Patient) userInfoRepository.findById(id)).getPrescriptions();
        }
        return null;
    }

    @ApiOperation(value = "Get a specific prescription of a specific patient with their ids")
    @GetMapping(path = "/patient/{user_id}/prescription/{script_id}")
    Prescription getSinglePrescription(@PathVariable int user_id, @PathVariable int script_id){
        if(userInfoRepository.findById(user_id).getUserType() == UserType.PATIENT) {
            return ((Patient) userInfoRepository.findById(user_id)).findPrescriptionById(script_id);
        }
        return null;
    }

    @ApiOperation(value = "Add prescription to a specific patient by id")
    @PostMapping(path = "/patient/{id}/prescription")
    String addPrescription(@PathVariable int id, @RequestBody Prescription request){
        Prescription prescription = request;
        if(prescription == null) {
            return failure;
        }
        prescriptionRepository.save(prescription);
        Patient patient = (Patient) userInfoRepository.findById(id);
        if(patient == null || patient.getUserType() != UserType.PATIENT){
            return failure;
        }
        prescription.setPatient(patient);
        patient.addPrescription(prescription);
        userInfoRepository.save(patient);
        prescriptionRepository.save(prescription);
        return success;
    }

    @ApiOperation(value = "Assign a specific prescription to a specific patient with their ids ")
    @PutMapping(path = "/patient/{user_id}/prescription/{script_id}")
    String assignScriptToPatient(@PathVariable int user_id, @PathVariable int script_id){
        Patient patient = (Patient) userInfoRepository.findById(user_id);
        Prescription prescription = prescriptionRepository.findById(script_id);
        if(patient == null || prescription == null || patient.getUserType() != UserType.PATIENT){
            return failure;
        }
        patient.addPrescription(prescription);
        prescription.setPatient(patient);
        userInfoRepository.save(patient);
        prescriptionRepository.save(prescription);
        return success;
    }
}
