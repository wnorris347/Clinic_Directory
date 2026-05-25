package CyHealth.Prescriptions;

import CyHealth.Patients.Patient;
import CyHealth.UsersInfo.UserInfo;
import CyHealth.UsersInfo.UserInfoRepository;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 *
 * @author Will Norris
 *
 */

@Api(value = "PrescriptionController", description = "REST Apis related to prescription entities, offering endpoints for retrieval, creation, and updating of prescriptions")
@RestController
public class PrescriptionController {

    @Autowired
    PrescriptionRepository prescriptionRepository;

    @Autowired
    UserInfoRepository userInfoRepository;

    private String success = "{\"message\": \"success\"}";
    private String failure = "{\"message\": \"failure\"}";

    @ApiOperation(value = "Get list of Prescriptions in the System")
    @GetMapping(path = "/prescription")
    Iterable<Prescription> getAllPrescriptions(){return prescriptionRepository.findAll();}

    @ApiOperation(value = "Get a specific prescription by id")
    @GetMapping(path = "/prescription/{id}")
    Prescription getPrescriptionById(@PathVariable int id){return prescriptionRepository.findById(id);}

    @ApiOperation(value = "Create a prescription in the System")
    @PostMapping(path = "/prescription")
    String createPrescription(@RequestBody Prescription prescription){
        if(prescription == null){
            return failure;
        }
        prescriptionRepository.save(prescription);
        return success;
    }

    @ApiOperation(value = "Update a specific prescription by id")
    @PutMapping(path = "/prescription/{id}")
    Prescription updatePrescription(@PathVariable int id, @RequestBody Prescription request){
        Prescription prescription = prescriptionRepository.findById(id);
        if(prescription == null){
            return null;
        }
        prescriptionRepository.save(request);
        return prescriptionRepository.findById(id);
    }

    @ApiOperation(value = "Delete a specific prescription by id")
    @DeleteMapping(path = "/prescription/{id}")
    String deletePrescription(@PathVariable int id){
        if(prescriptionRepository.existsById(id)) {
            Prescription prescription = prescriptionRepository.findById(id);
            Patient patient = prescription.getPatient();
            if(patient != null){
                prescription.setPatient(null);
                patient.removePrescription(prescription);
                prescriptionRepository.save(prescription);
                userInfoRepository.save(patient);
            }
            prescriptionRepository.deleteById(id);
            return success;
        }
        return failure;
    }
}
