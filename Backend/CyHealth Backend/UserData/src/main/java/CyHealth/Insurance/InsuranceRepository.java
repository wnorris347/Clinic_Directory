package CyHealth.Insurance;

import CyHealth.Events.Event;
import CyHealth.Prescriptions.Prescription;
import org.springframework.data.repository.CrudRepository;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author Will Norris
 *
 */

public interface InsuranceRepository extends CrudRepository<Insurance, Integer> {
    Insurance findById(int id);

    @Transactional
    void deleteById(int id);

    default Insurance findByPolicyNo(long policyNo){
        for(Insurance insurance : this.findAll()){
            if(insurance.getPolicyNo() == policyNo){
                return insurance;
            }
        }
        return null;
    }
}
