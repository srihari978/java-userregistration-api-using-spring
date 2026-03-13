package StudenmanagementSystem.Repository;

import StudenmanagementSystem.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface studentRepository extends JpaRepository<Student,Long> {
    Long id(long id);
}
