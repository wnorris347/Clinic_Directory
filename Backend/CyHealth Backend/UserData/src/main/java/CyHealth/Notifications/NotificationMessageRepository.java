package CyHealth.Notifications;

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
public interface NotificationMessageRepository extends CrudRepository<NotificationMessage, Integer> {
    NotificationMessage findById(int id);

    @Transactional
    void deleteById(int id);
}
