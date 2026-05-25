package CyHealth.UsersInfo;

import java.util.List;

import CyHealth.Patients.Patient;
import CyHealth.Users.User;
import CyHealth.Users.UserRepository;
import CyHealth.Vitals.Vital;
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

@Api(value = "UserInfoController", description = "REST Apis related to user information entities, providing endpoints for retrieval, creation, updating, deletion, and associating user information with users")
@RestController
public class UserInfoController {

    @Autowired
    UserInfoRepository userInfoRepository;

    @Autowired
    UserRepository userRepository;

    private String success = "{\"message\":\"success\"}";
    private String failure = "{\"message\":\"failure\"}";

    @ApiOperation(value = "Get a list of UserInfos in the System")
    @GetMapping(path = "/userInfo")
    Iterable<UserInfo> getAllUserInfo(){
        return userInfoRepository.findAll();
    }

    @ApiOperation(value = "Get a specific UserInfo by id")
    @GetMapping(path = "/userInfo/{id}")
    UserInfo getUserInfoById( @PathVariable int id){
        return userInfoRepository.findById(id);
    }

    @ApiOperation(value = "Create a UserInfo in the System")
    @PostMapping(path = "/userInfo")
    String createUserInfo(@RequestBody UserInfo userInfo){
        if (userInfo == null)
            return failure;
        userInfoRepository.save(userInfo);
        return success;
    }

    @ApiOperation(value = "Update a specific userinfo by id")
    @PutMapping("/userInfo/{id}")
    UserInfo updateUserInfo(@PathVariable int id, @RequestBody UserInfo request){
        UserInfo userInfo = userInfoRepository.findById(id);
        if(userInfo == null)
            return null;
        userInfoRepository.save(request);
        return userInfoRepository.findById(id);
    }

    @ApiOperation(value = "Delete a specific userinfo by id")
    @DeleteMapping(path = "/userInfo/{id}")
    String deleteUserInfo(@PathVariable int id){
        if(userInfoRepository.existsById(id)) {
            UserInfo info = userInfoRepository.findById(id);
            User user = info.getUser();
            if (user != null) {
                user.setUserInfo(null);
                info.setUser(null);
                userRepository.save(user);
                userInfoRepository.save(info);
            }
            userInfoRepository.deleteById(id);
            return success;
        }
        return failure;
    }
}
