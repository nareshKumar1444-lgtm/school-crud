package CRUD.example.schoolDatabase.service;


import CRUD.example.schoolDatabase.dto.StudentRequestDTO;
import CRUD.example.schoolDatabase.entity.Classes;
import CRUD.example.schoolDatabase.entity.School;
import CRUD.example.schoolDatabase.entity.Students;
import CRUD.example.schoolDatabase.repository.ClassRepository;
import CRUD.example.schoolDatabase.repository.SchoolRepository;
import CRUD.example.schoolDatabase.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    @Autowired
    private StudentRepository studentRepository;
    @Autowired
    private ClassRepository classRepository;

    public List<Students> getAllStudents()
    {
        return studentRepository.findAll();
    }
    public Optional<Students> getStudentFindById(Long id)
    {
        return studentRepository.findById(id);
    }
    public Students createStudent(StudentRequestDTO studentRequestDTO)
    {
        Students students = new Students();
        students.setName(studentRequestDTO.getName());
        students.setAge(studentRequestDTO.getAge());
        Classes classes = classRepository.findById(studentRequestDTO.getClassId())
                .orElseThrow(()->new RuntimeException("Class is not found"+studentRequestDTO.getClassId()));
        students.setClasses(classes);

        return studentRepository.save(students);
    }
    public Students updateStudent(Long id, Students updateStudent)
    {
        return studentRepository.findById(id).map(students1 -> {
            students1.setName(updateStudent.getName());
            students1.setAge(updateStudent.getAge());
            return studentRepository.save(students1);
        }).orElseThrow(()->new RuntimeException("Student not found"));
    }
    public void deleteStudent(Long id)
    {
        studentRepository.deleteById(id);
    }
}
