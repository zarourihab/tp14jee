package ma.ens.springbash.repository;

import ma.ens.springbash.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}