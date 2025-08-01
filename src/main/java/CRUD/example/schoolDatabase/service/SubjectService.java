package CRUD.example.schoolDatabase.service;


import CRUD.example.schoolDatabase.dto.SubjectRequestDTO;
import CRUD.example.schoolDatabase.entity.Classes;
import CRUD.example.schoolDatabase.entity.Subjects;
import CRUD.example.schoolDatabase.entity.Teachers;
import CRUD.example.schoolDatabase.repository.ClassRepository;
import CRUD.example.schoolDatabase.repository.SubjectRepository;
import CRUD.example.schoolDatabase.repository.TeacherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SubjectService {
    @Autowired
    private SubjectRepository subjectRepository;

    @Autowired
    private ClassRepository classRepository;

    @Autowired
    private TeacherRepository teacherRepository;

    public List<Subjects> getAllSubjects()
    {
        return subjectRepository.findAll();
    }
    public Optional<Subjects> getSubjectFindById(Long id)
    {
        return subjectRepository.findById(id);
    }
    public Subjects createSubject(SubjectRequestDTO subjectRequestDTO)
    {
        Subjects subjects = new Subjects();
        subjects.setName(subjectRequestDTO.getName());
        Classes classes = classRepository.findById(subjectRequestDTO.getClassId()).orElseThrow(()->
                new RuntimeException("Class is not found"+subjectRequestDTO.getClassId())
                );
        subjects.setClasses(classes);
        Teachers teachers = teacherRepository.findById(subjectRequestDTO.getTeacherId())
                .orElseThrow(()->new RuntimeException("Teacher is not found"+subjectRequestDTO.getTeacherId()));
        subjects.setTeachers(teachers);
        return subjectRepository.save(subjects);
    }
    public Subjects updateSubject(Long id,Subjects updateSubject)
    {
        return subjectRepository.findById(id).map(subjects ->{
            subjects.setName(updateSubject.getName());
            subjects.setTeachers(updateSubject.getTeachers());
            subjects.setClasses(updateSubject.getClasses());
            return subjectRepository.save(subjects);
        }).orElseThrow(()-> new RuntimeException("Subject not found"));
    }
    public void deleteSubject(Long id)
    {
        subjectRepository.deleteById(id);
    }
}
