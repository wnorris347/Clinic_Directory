package onetoone.Prescriptions;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import onetoone.Users.User;
import onetoone.Users.UserRepository;

/**
 * 
 * @author Vivek Bengre
 * 
 */ 

@RestController
public class PrescriptionController {

    @Autowired
    PrescriptionRepository prescriptionRepository;

    @Autowired
    UserRepository userRepository;
    
    private String success = "{\"message\":\"success\"}";
    private String failure = "{\"message\":\"failure\"}";

    @GetMapping(path = "/prescriptions")
    List<Prescription> getAllPrescriptions(){
        return prescriptionRepository.findAll();
    }

    @GetMapping(path = "/prescriptions/{id}")
    Prescription getPrescriptionById(@PathVariable int id){
        return prescriptionRepository.findById(id);
    }

    @PostMapping(path = "/prescriptions")
    String createPrescription(@RequestBody Prescription Prescription){
        if (Prescription == null)
            return failure;
        prescriptionRepository.save(Prescription);
        return success;
    }

    @PutMapping(path = "/prescriptions/{id}")
    Prescription updatePrescriptions(@PathVariable int id, @RequestBody Prescription request){
        Prescription prescription = prescriptionRepository.findById(id);
        if(prescription == null)
            return null;
        prescriptionRepository.save(request);
        return prescriptionRepository.findById(id);
    }

    @DeleteMapping(path = "/prescriptions/{id}")
    String deletePrescription(@PathVariable int id){

        // Check if there is an object depending on user and then remove the dependency
        User user = userRepository.findByPrescription_Id(id);
        user.setPrescription(null);
        userRepository.save(user);

        // delete the laptop if the changes have not been reflected by the above statement
        prescriptionRepository.deleteById(id);
        return success;
    }
}
