package CyHealth.Users;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author Eunchong Oh
 *
 */

public interface UserRepository extends JpaRepository<User, Integer> {
    User findById(int id);

    default User findByPasswordIgnoreCase(String password){
        for(int i = 0; i < this.findAll().size(); i++){
            if(this.findAll().get(i).getPassword().equalsIgnoreCase(password)){
                return this.findAll().get(i);
            }
        }
        return null;
    }

    @Transactional
    void deleteById(int id);
}
