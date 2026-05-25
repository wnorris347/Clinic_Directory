package CyHealth.Vitals;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author Will Norris
 *
 */

public interface VitalRepository extends JpaRepository<Vital, Integer> {
    Vital findById(int id);

    default Vital findByHeightAndWeight(double height, double weight){
        for(Vital vital : this.findAll()){
            if((Math.abs(vital.getHeight() - height) < 0.001) && (Math.abs(vital.getWeight() - weight) < 0.001)){
                return vital;
            }
        }
        return null;
    }

    @Transactional
    void deleteById(int id);
}
