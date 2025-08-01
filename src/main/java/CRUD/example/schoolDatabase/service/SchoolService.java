package CRUD.example.schoolDatabase.service;

import CRUD.example.schoolDatabase.entity.School;
import CRUD.example.schoolDatabase.repository.SchoolRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SchoolService {
    @Autowired
    private SchoolRepository schoolRepository;

    public List<School> getAllSchools()
    {
        return schoolRepository.findAll();
    }
    public Optional<School> getSchoolById(Long id)
    {
        return schoolRepository.findById(id);
    }
    public School createSchool(School school)
    {
        return schoolRepository.save(school);
    }
    public School updateSchool(Long id, School updatedSchool)
    {
        return schoolRepository.findById(id).map(school -> {
            school.setName(updatedSchool.getName());
            school.setAddress(updatedSchool.getAddress());
            return schoolRepository.save(school);
        }).orElseThrow(()-> new RuntimeException("School not found"));
    }
    public void deleteSchool(Long id)
    {
        schoolRepository.deleteById(id);
    }
}
