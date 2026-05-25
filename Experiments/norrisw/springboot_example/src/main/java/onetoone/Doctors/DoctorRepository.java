package onetoone.Doctors;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
    Doctor findById(int id);

    @Transactional
    void deleteById(int id);
}
