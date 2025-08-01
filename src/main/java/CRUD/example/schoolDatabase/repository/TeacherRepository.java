package CRUD.example.schoolDatabase.repository;

import CRUD.example.schoolDatabase.entity.Teachers;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TeacherRepository extends JpaRepository<Teachers, Long> {
}
