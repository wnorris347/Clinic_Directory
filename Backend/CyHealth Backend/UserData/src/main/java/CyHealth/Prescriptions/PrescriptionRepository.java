package CyHealth.Prescriptions;

import CyHealth.Users.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author Will Norris
 *
 */

@Repository
public interface PrescriptionRepository extends JpaRepository<Prescription, Integer> {
    Prescription findById(int id);

    @Transactional
    void deleteById(int id);

    default Prescription findByDrugIgnoreCase(String drug){
        for(int i = 0; i < this.findAll().size(); i++){
            if(this.findAll().get(i).getDrug().equalsIgnoreCase(drug)){
                return this.findAll().get(i);
            }
        }
        return null;
    }
}
