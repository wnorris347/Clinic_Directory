package CyHealth.Insurance;

import CyHealth.Patients.Patient;
import CyHealth.Prescriptions.Prescription;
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

@Api(value = "InsuranceController", description = "REST Apis related to insurance entities, providing endpoints for retrieval, creation, updating, and deletion of insurance policies, as well as associating insurance policies with patients")
@RestController
public class InsuranceController {
    @Autowired
    InsuranceRepository insuranceRepository;

    @Autowired
    UserInfoRepository userInfoRepository;

    private String success = "{\"message\":\"success\"}";
    private String failure = "{\"message\":\"failure\"}";

    @ApiOperation(value = "Get a list of insurance policies in the System")
    @GetMapping(path = "/insurance")
    Iterable<Insurance> getAllInsurance(){
        return insuranceRepository.findAll();
    }

    @ApiOperation(value = "Get a specific insurance policy by id")
    @GetMapping(path = "/insurance/{id}")
    Insurance getInsuranceById( @PathVariable int id){
        return insuranceRepository.findById(id);
    }

    @ApiOperation(value = "create an insurance policy in the System")
    @PostMapping(path = "/insurance")
    String createInsurance(@RequestBody Insurance insurance){
        if (insurance == null)
            return failure;
        insuranceRepository.save(insurance);
        return success;
    }

    @ApiOperation(value = "Update a specific insurance policy by id")
    @PutMapping("/insurance/{id}")
    Insurance updateInsurance(@PathVariable int id, @RequestBody Insurance request){
        Insurance insurance = insuranceRepository.findById(id);
        if(insurance == null)
            return null;
        insuranceRepository.save(request);
        return insuranceRepository.findById(id);
    }

    @ApiOperation(value = "Delete a specific insurance policy in the System")
    @DeleteMapping(path = "/insurance/{id}")
    String deleteInsurance(@PathVariable int id){
        if(insuranceRepository.existsById(id)) {
            Insurance insurance = insuranceRepository.findById(id);
            Patient patient = insurance.getPatient();
            if(patient != null){
                insurance.setPatient(null);
                patient.setInsurance(null);
                insuranceRepository.save(insurance);
                userInfoRepository.save(patient);
            }
            insuranceRepository.deleteById(id);
            return success;
        }
        return failure;
    }

    @ApiOperation(value = "Add a specific insurance policy to a specific patient with their ids")
    @PutMapping("/insurance/{insuranceID}/{patientID}")
    String addInsurance(@PathVariable int insuranceID, @PathVariable int patientID){
        Insurance insurance = insuranceRepository.findById(insuranceID);
        Patient patient = (Patient) userInfoRepository.findById(patientID);
        if(insurance == null || patient == null || patient.getUserType() != UserType.PATIENT)
            return failure;
        insuranceRepository.save(insurance);
        insurance.setPatient(patient);
        patient.setInsurance(insurance);
        insuranceRepository.save(insurance);
        userInfoRepository.save(patient);
        return success;
    }
}

