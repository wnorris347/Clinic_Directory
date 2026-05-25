package CyHealth.UsersInfo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Eunchong Oh
 *
 */

public interface UserInfoRepository extends JpaRepository<UserInfo, Integer> {
    UserInfo findById(int id);

    @Transactional
    void deleteById(int id);


    default UserInfo findByPhoneNumberIgnoreCase(String phoneNumber) {
        for (UserInfo info : this.findAll()) {
            if (info.getPhoneNumber() != null && info.getPhoneNumber().equalsIgnoreCase(phoneNumber)) {
                return info;
            }
        }
        return null;
    }

    default UserInfo findByLastNameIgnoreCase(String lastName){
        for(int i = 0; i < this.findAll().size(); i++){
            if(this.findAll().get(i).getLastName().equalsIgnoreCase(lastName)){
                return this.findAll().get(i);
            }
        }
        return null;
    }
}
