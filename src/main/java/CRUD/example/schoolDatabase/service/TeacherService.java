package CRUD.example.schoolDatabase.service;

import CRUD.example.schoolDatabase.dto.TeacherRequestDTO;
import CRUD.example.schoolDatabase.entity.School;
import CRUD.example.schoolDatabase.entity.Teachers;
import CRUD.example.schoolDatabase.repository.SchoolRepository;
import CRUD.example.schoolDatabase.repository.TeacherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TeacherService {
    @Autowired
    private TeacherRepository teacherRepository;
    @Autowired
    private SchoolRepository schoolRepository;
    public List<Teachers> getAllTeachers()
    {
        return teacherRepository.findAll();
    }
    public Optional<Teachers> getTeacherFindById(Long id)
    {
        return teacherRepository.findById(id);
    }
    public Teachers createTeacher(TeacherRequestDTO teacherDTO)
    {
        Teachers teachers = new Teachers();
        teachers.setName(teacherDTO.getName());
        School school = schoolRepository.findById(teacherDTO.getSchoolId())
                .orElseThrow(()-> new RuntimeException("Shool ID not found: "+teacherDTO.getSchoolId()));
        teachers.setSchool(school);
        return teacherRepository.save(teachers);
    }
    public Teachers updateTeacher(Long id, TeacherRequestDTO teacherRequestDTO)
    {
        return teacherRepository.findById(id).map(teachers -> {
            teachers.setName(teacherRequestDTO.getName());
            if(teacherRequestDTO.getSchoolId()!=null)
            {
                Optional<School> school = schoolRepository.findById(teacherRequestDTO.getSchoolId());
                school.ifPresent(teachers::setSchool);
            }
            return teacherRepository.save(teachers);
        }).orElseThrow(()-> new RuntimeException("Teacher not found"));
    }
    public void DeleteTeacher(Long id)
    {
        teacherRepository.deleteById(id);
    }
}
