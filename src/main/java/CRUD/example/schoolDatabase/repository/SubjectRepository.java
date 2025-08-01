package CRUD.example.schoolDatabase.repository;

import CRUD.example.schoolDatabase.entity.Subjects;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SubjectRepository extends JpaRepository<Subjects,Long> {
}
