package CRUD.example.schoolDatabase.repository;

import CRUD.example.schoolDatabase.entity.Classes;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClassRepository extends JpaRepository<Classes,Long> {
}
