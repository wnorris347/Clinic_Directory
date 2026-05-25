package CyHealth.Receptionists;

import CyHealth.Doctors.Doctor;
import CyHealth.Prescriptions.Prescription;
import CyHealth.UsersInfo.UserInfo;
import CyHealth.UsersInfo.UserInfoRepository;
import CyHealth.UsersInfo.UserType;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Will Norris
 *
 */

@Api(value = "ReceptionistController", description = "REST Apis related to receptionist entities, providing endpoints for retrieval, creation, and updating of receptionists")
@RestController
public class ReceptionistController {
    @Autowired
    UserInfoRepository userInfoRepository;

    private String success = "{\"message\": \"success\"}";
    private String failure = "{\"message\": \"failure\"}";

    @ApiOperation(value = "Get a list of Receptionists in the System")
    @GetMapping(path = "/receptionist")
    Iterable<Receptionist> getAllReceptionists(){
        ArrayList<Receptionist> result = new ArrayList<>();
        List<UserInfo> users = userInfoRepository.findAll();
        for (UserInfo user : users) {
            if (user.getUserType() == UserType.RECEPTIONIST) {
                result.add((Receptionist) user);
            }
        }
        return result;
    }

    @ApiOperation(value = "Get a specific receptionist by id")
    @GetMapping(path = "/receptionist/{id}")
    Receptionist getReceptionistById(@PathVariable int id){
        if(userInfoRepository.findById(id).getUserType() == UserType.RECEPTIONIST){
            return (Receptionist) userInfoRepository.findById(id);
        }
        return null;
    }

    @ApiOperation(value = "Create a receptionist in the System")
    @PostMapping(path = "/receptionist")
    String createReceptionist(@RequestBody Receptionist receptionist){
        if(receptionist == null || receptionist.getUserType() != UserType.RECEPTIONIST){
            return failure;
        }
        userInfoRepository.save(receptionist);
        return success;
    }

    @ApiOperation(value = "Update a specific receptionist by id")
    @PutMapping(path = "/receptionist/{id}")
    Receptionist updateReceptionist(@PathVariable int id, @RequestBody Receptionist request){
        Receptionist receptionist = (Receptionist) userInfoRepository.findById(id);
        if(receptionist == null || receptionist.getUserType() != UserType.RECEPTIONIST){
            return null;
        }
        userInfoRepository.save(request);
        return (Receptionist) userInfoRepository.findById(id);
    }
}
