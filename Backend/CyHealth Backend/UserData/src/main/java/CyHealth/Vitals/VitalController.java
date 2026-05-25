package CyHealth.Vitals;

import CyHealth.Patients.Patient;
import CyHealth.Prescriptions.Prescription;
import CyHealth.UsersInfo.UserInfo;
import CyHealth.UsersInfo.UserInfoRepository;
import CyHealth.UsersInfo.UserType;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 *
 * @author Will Norris
 *
 */

@Api(value = "VitalController", description = "REST Apis related to vitals entities, providing endpoints for retrieval, creation, updating, and deletion of vitals, as well as associating vitals with patients")
@RestController
public class VitalController {
    @Autowired
    VitalRepository vitalRepository;

    @Autowired
    UserInfoRepository userInfoRepository;

    private String success = "{\"message\":\"success\"}";
    private String failure = "{\"message\":\"failure\"}";

    @ApiOperation(value = "Get a list of vitals in the System")
    @GetMapping(path = "/vital")
    List<Vital> getAllVital(){
        return vitalRepository.findAll();
    }

    @ApiOperation(value = "Get a specific vital by id")
    @GetMapping(path = "/vital/{id}")
    Vital getVitalById( @PathVariable int id){
        return vitalRepository.findById(id);
    }

    @ApiOperation(value = "create a vital in the System")
    @PostMapping(path = "/vital")
    String createVital(@RequestBody Vital vital){
        if (vital == null)
            return failure;
        vitalRepository.save(vital);
        return success;
    }

    @ApiOperation(value = "Update a specific vital by id")
    @PutMapping("/vital/{id}")
    Vital updateVital(@PathVariable int id, @RequestBody Vital request){
        Vital vital = vitalRepository.findById(id);
        if(vital == null)
            return null;
        vitalRepository.save(request);
        return vitalRepository.findById(id);
    }

    @ApiOperation(value = "Delete a specific vital in the System")
    @DeleteMapping(path = "/vital/{id}")
    String deleteVital(@PathVariable int id){
        if(vitalRepository.existsById(id)) {
            Vital vital = vitalRepository.findById(id);
            Patient patient = vital.getPatient();
            if (patient != null) {
                vital.setPatient(null);
                patient.setVitals(null);
                vitalRepository.save(vital);
                userInfoRepository.save(patient);
            }
            vitalRepository.deleteById(id);
            return success;
        }
        return failure;
    }

    @ApiOperation(value = "Add a specific vital to a specific patient with their ids")
    @PutMapping("/vital/{vitalID}/{patientID}")
    String addVital(@PathVariable int vitalID, @PathVariable int patientID){
        Vital vital = vitalRepository.findById(vitalID);
        Patient patient = (Patient) userInfoRepository.findById(patientID);
        if(vital == null || patient ==null || patient.getUserType() != UserType.PATIENT)
            return failure;
        vitalRepository.save(vital);
        vital.setPatient(patient);
        patient.setVitals(vital);
        vitalRepository.save(vital);
        userInfoRepository.save(patient);
        return success;
    }
}
