package CRUD.example.schoolDatabase.service;


import CRUD.example.schoolDatabase.dto.ClassRequestDTO;
import CRUD.example.schoolDatabase.entity.Classes;
import CRUD.example.schoolDatabase.entity.School;
import CRUD.example.schoolDatabase.repository.ClassRepository;
import CRUD.example.schoolDatabase.repository.SchoolRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClassService {
    @Autowired
    private ClassRepository classRepository;
    @Autowired
    private SchoolRepository schoolRepository;
    public List<Classes> getAllClasses()
    {
        return classRepository.findAll();
    }
    public Optional<Classes> getClassById(Long id)
    {
        return classRepository.findById(id);
    }
    public Classes createClass(ClassRequestDTO classRequestDTO)
    {
        Classes classes = new Classes();
        classes.setClassName(classRequestDTO.getClassName());
        School school = schoolRepository.findById(classRequestDTO.getSchoolId())
                .orElseThrow(()->new RuntimeException("School is not found"+classRequestDTO.getSchoolId()));
        classes.setSchool(school);
        return classRepository.save(classes);
    }
    public Classes updateClass(Long id, Classes updateClass)
    {
        return classRepository.findById(id).map(classes -> {
            classes.setClassName(updateClass.getClassName());
            classes.setSchool(updateClass.getSchool());
            return classRepository.save(classes);
        }).orElseThrow(()-> new RuntimeException("Class not found"));
    }
    public void deleteClass(Long id)
    {
        classRepository.deleteById(id);
    }
}
