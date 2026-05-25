package CyHealth.Scheduling;

import CyHealth.Users.User;
import org.springframework.data.repository.CrudRepository;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author Will Norris
 *
 */

public interface ShiftRepository extends CrudRepository<Shift, Integer> {
    Shift findById(int id);

    @Transactional
    void deleteById(int id);
}
