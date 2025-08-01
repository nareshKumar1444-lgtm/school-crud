package CRUD.example.schoolDatabase.repository;

import CRUD.example.schoolDatabase.entity.School;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SchoolRepository extends JpaRepository<School, Long> {
}
