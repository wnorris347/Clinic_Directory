package CyHealth.Users;

import java.util.List;

import CyHealth.Notifications.NotificationMessageRepository;
import CyHealth.Patients.Patient;
import CyHealth.Receptionists.Receptionist;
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

import CyHealth.UsersInfo.UserInfo;
import CyHealth.UsersInfo.UserInfoRepository;

@Api(value = "UserController", description = "REST Apis related to user entities, offering endpoints for retrieval, creation, updating, deletion, and associating user information with users, as well as creating new patient information under a user")
@RestController
public class UserController {

    @Autowired
    UserRepository userRepository;

    @Autowired
    UserInfoRepository userInfoRepository;

    @Autowired
    NotificationMessageRepository notificationMessageRepository;

    private String success = "{\"message\":\"success\"}";
    private String failure = "{\"message\":\"failure\"}";

    @ApiOperation(value = "Get a list of Users in the System")
    @GetMapping(path = "/users")
    List<User> getAllUsers(){
        return userRepository.findAll();
    }

    @ApiOperation(value = "Get a specific user by id")
    @GetMapping(path = "/users/{id}")
    User getUserById( @PathVariable int id){
        return userRepository.findById(id);
    }

    @ApiOperation(value = "Create a User in the System")
    @PostMapping(path = "/users")
    String createUser(@RequestBody User user){
        if (user == null)
            return failure;
        userRepository.save(user);
        return success;
    }

    @ApiOperation(value = "Update a specific user by id")
    @PutMapping("/users/{id}")
    User updateUser(@PathVariable int id, @RequestBody User request){
        User user = userRepository.findById(id);
        if(user == null)
            return null;
        userRepository.save(request);
        return userRepository.findById(id);
    }

    @ApiOperation(value = "Assign a specific userInfo to a specific user with their ids")
    @PutMapping("/users/{userId}/userInfo/{userInfoId}")
    String assignUserInfoToUser(@PathVariable int userId,@PathVariable int userInfoId){
        User user = userRepository.findById(userId);
        UserInfo userInfo = userInfoRepository.findById(userInfoId);
        if(user == null || userInfo == null)
            return failure;
        userInfo.setUser(user);
        user.setUserInfo(userInfo);
        userRepository.save(user);
        return success;
    }

    @ApiOperation(value = "Delete a specific user in the System by id")
    @DeleteMapping(path = "/users/{id}")
    String deleteUser(@PathVariable int id){
        if(userRepository.existsById(id)) {
            userRepository.deleteById(id);
            return success;
        }
        return failure;
    }

    @ApiOperation(value = "Create a patient info and assign to a specific user by id")
    @PostMapping(path = "/user/{id}/patient")
    String newPatientInfo(@PathVariable int id, @RequestBody Patient request){
        User user = userRepository.findById(id);
        Patient patient = request;
        if(patient == null){
            return failure;
        }
        userInfoRepository.save(patient);
        user.setUserInfo(patient);
        patient.setUser(user);
        userRepository.save(user);
        userInfoRepository.save(patient);
        return success;
    }

    @DeleteMapping(path = "/user/{id}/notif/{notifId}")
    String deleteNotification(@PathVariable int id, @PathVariable int notifId) {
        User user = userRepository.findById(id);
        if(user == null){
            return failure;
        }
        boolean removed = false;
        for (int i = 0; i < user.getNotificationMessageList().size(); i++) {
            if (user.getNotificationMessageList().get(i).getId() == notifId) {
                user.getNotificationMessageList().remove(i);
                removed = true;
            }
            if(!removed){
                return failure;
            }
        }
        notificationMessageRepository.deleteById(notifId);
        userRepository.save(user);
        return success;
    }

    @ApiOperation(value = "Unassign a user's userinfo")
    @PutMapping(path = "/users/{id}/userInfo")
    String unassignInfo(@PathVariable int id){
        User user = userRepository.findById(id);
        if(user == null || user.getUserInfo() == null){
            return failure;
        }
        UserInfo info = user.getUserInfo();
        user.setUserInfo(null);
        info.setUser(null);
        userRepository.save(user);
        userInfoRepository.save(info);
        return success;
    }
}
