package CyHealth.Doctors;

import CyHealth.Administrators.Admin;
import CyHealth.Patients.Patient;
import CyHealth.UsersInfo.UserInfo;
import CyHealth.UsersInfo.UserInfoRepository;
import CyHealth.UsersInfo.UserType;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Will Norris
 *
 */

@Api(value = "DoctorController", description = "REST Apis related to doctor entities, providing endpoints for retrieval, creation, updating, and various operations involving patients")
@RestController
public class DoctorController {
    @Autowired
    UserInfoRepository userInfoRepository;

    private String success = "{\"message\": \"success\"}";
    private String failure = "{\"message\": \"failure\"}";

    @ApiOperation(value = "Get list of Doctors in the System", response = Doctor.class, responseContainer = "List")
    @GetMapping(path = "/doctor")
    Iterable<Doctor> getAllDoctors(){
        ArrayList<Doctor> result = new ArrayList<>();
        List<UserInfo> users = userInfoRepository.findAll();
        for (UserInfo user : users) {
            if (user.getUserType() == UserType.DOCTOR) {
                result.add((Doctor) user);
            }
        }
        return result;
    }

    @ApiOperation(value = "Get specific Doctor by id", response = Doctor.class)
    @GetMapping(path = "/doctor/{id}")
    Doctor getDoctorById(@PathVariable int id){
        if(userInfoRepository.findById(id).getUserType() == UserType.DOCTOR){
            return (Doctor) userInfoRepository.findById(id);
        }
        return null;
    }

    @ApiOperation(value = "Create a Doctor in the System")
    @PostMapping(path = "/doctor")
    String createDoctor(@RequestBody Doctor doctor){
        if(doctor == null || doctor.getUserType() != UserType.DOCTOR){
            return failure;
        }
        userInfoRepository.save(doctor);
        return success;
    }

    @ApiOperation(value = "Update a Doctor by id")
    @PutMapping(path = "/doctor/{id}")
    Doctor updateDoctor(@PathVariable int id, @RequestBody Doctor request){
        Doctor doctor = (Doctor) userInfoRepository.findById(id);
        if(doctor == null || doctor.getUserType() != UserType.DOCTOR){
            return null;
        }
        userInfoRepository.save(request);
        return (Doctor) userInfoRepository.findById(id);
    }

    @ApiOperation(value = "Get list of patients of specific doctor by id", response = Patient.class, responseContainer = "List")
    @GetMapping(path = "/doctor/{id}/patient")
    List<Patient> getDoctorPatients(@PathVariable int id){
        if(userInfoRepository.findById(id).getUserType() == UserType.DOCTOR) {
            return ((Doctor) userInfoRepository.findById(id)).getPatients();
        }
        return null;
    }

    @ApiOperation(value = "Get a specific patient of a specific doctor with their ids")
    @GetMapping(path = "/doctor/{doc_id}/patient/{patient_id}")
    Patient getSinglePatient(@PathVariable int doc_id, @PathVariable int patient_id){
        if(userInfoRepository.findById(doc_id).getUserType() == UserType.DOCTOR) {
            return ((Doctor) userInfoRepository.findById(doc_id)).findPatientById(patient_id);
        }
        return null;
    }

    @ApiOperation(value = "Add prescription to specific patient by a specific doctor by id")
    @PostMapping(path = "/doctor/{id}/patient")
    String addPrescription(@PathVariable int id, @RequestBody Patient request){
        Patient patient = request;
        if(patient == null) {
            return failure;
        }
        userInfoRepository.save(patient);
        Doctor doctor = (Doctor) userInfoRepository.findById(id);
        if(doctor == null || doctor.getUserType() != UserType.DOCTOR){
            return failure;
        }
        doctor.addPatient(patient);
        patient.setDoctor(doctor);
        userInfoRepository.save(patient);
        userInfoRepository.save(doctor);
        return success;
    }

    @ApiOperation(value = "Assign prescription to a specific patient by id")
    @PutMapping(path = "/doctor/{doc_id}/patient/{patient_id}")
    String assignScriptToPatient(@PathVariable int doc_id, @PathVariable int patient_id){
        Doctor doctor = (Doctor) userInfoRepository.findById(doc_id);
        Patient patient = (Patient) userInfoRepository.findById(patient_id);
        if(patient == null || doctor == null || patient.getUserType() != UserType.PATIENT || doctor.getUserType() != UserType.DOCTOR){
            return failure;
        }
        patient.setDoctor(doctor);
        doctor.addPatient(patient);
        userInfoRepository.save(patient);
        userInfoRepository.save(doctor);
        return success;
    }

    @DeleteMapping(path = "/doctor/{doc_id}/patient/{patient_id}")
    String removePatientForDoctor(@PathVariable int doc_id, @PathVariable int patient_id) {
        Doctor doctor = (Doctor) userInfoRepository.findById(doc_id);
        Patient patient = (Patient) userInfoRepository.findById(patient_id);
        if(patient == null || doctor == null || patient.getUserType() != UserType.PATIENT || doctor.getUserType() != UserType.DOCTOR){
            return failure;
        }
        patient.setDoctor(null);
        doctor.removePatient(patient);
        userInfoRepository.save(doctor);
        userInfoRepository.save(patient);
        return success;
    }
}
