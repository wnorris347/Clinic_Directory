package CyHealth.Administrators;

import CyHealth.Administrators.Admin;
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

@Api(value = "AdminController", description = "REST Apis related to admin entities, providing endpoints for retrieval, creation, and updating")
@RestController
public class AdminController {
    @Autowired
    UserInfoRepository userInfoRepository;

    private String success = "{\"message\": \"success\"}";
    private String failure = "{\"message\": \"failure\"}";

    @ApiOperation(value = "Get list of Admins in the System")
    @GetMapping(path = "/admin")
    Iterable<Admin> getAllAdmins(){
        ArrayList<Admin> result = new ArrayList<>();
        List<UserInfo> users = userInfoRepository.findAll();
        for (UserInfo user : users) {
            if (user.getUserType() == UserType.ADMIN) {
                result.add((Admin) user);
            }
        }
        return result;
    }

    @ApiOperation(value = "Get specific Admin by id")
    @GetMapping(path = "/admin/{id}")
    Admin getAdminById(@PathVariable int id){
        if(userInfoRepository.findById(id).getUserType() == UserType.ADMIN){
            return (Admin) userInfoRepository.findById(id);
        }
        return null;
    }

    @ApiOperation(value = "Create an Admin in the System")
    @PostMapping(path = "/admin")
    String createAdmin(@RequestBody Admin admin){
        if(admin == null || admin.getUserType() != UserType.ADMIN){
            return failure;
        }
        userInfoRepository.save(admin);
        return success;
    }

    @ApiOperation(value = "Update an Admin by id")
    @PutMapping(path = "/admin/{id}")
    Admin updateAdmin(@PathVariable int id, @RequestBody Admin request){
        Admin admin = (Admin) userInfoRepository.findById(id);
        if(admin == null || admin.getUserType() != UserType.ADMIN){
            return null;
        }
        userInfoRepository.save(request);
        return (Admin) userInfoRepository.findById(id);
    }
}
