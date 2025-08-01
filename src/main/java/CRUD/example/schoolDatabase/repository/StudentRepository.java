package CRUD.example.schoolDatabase.repository;

import CRUD.example.schoolDatabase.entity.Students;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Students,Long> {
}
