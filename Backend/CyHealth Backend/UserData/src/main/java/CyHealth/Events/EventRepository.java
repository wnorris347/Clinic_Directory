package CyHealth.Events;

import CyHealth.Patients.Patient;
import org.springframework.data.repository.CrudRepository;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author Will Norris
 *
 */

public interface EventRepository extends CrudRepository<Event, Integer> {
    Event findById(int id);

    @Transactional
    void deleteById(int id);
}
