package CRUD.example.schoolDatabase.controller;


import CRUD.example.schoolDatabase.entity.School;
import CRUD.example.schoolDatabase.repository.SchoolRepository;
import CRUD.example.schoolDatabase.service.SchoolService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/school")
public class SchoolController {
    @Autowired
    private SchoolService schoolService;

    @GetMapping("/findAll")
    public List<School> getAllSchools()
    {
        return schoolService.getAllSchools();
    }
    @GetMapping("/findBy/{id}")
    public ResponseEntity<School> getSchoolFindById(@PathVariable Long id)
    {
        return schoolService.getSchoolById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
    @PostMapping("/save")
    public School createSchool(@RequestBody School school)
    {
        return schoolService.createSchool(school);
    }
    @PutMapping("/updateBy/{id}")
    public School updateSchool(@PathVariable Long id, @RequestBody School updateSchool)
    {
        return schoolService.updateSchool(id,updateSchool);
    }
    @DeleteMapping("/deleteBy/{id}")
    public ResponseEntity<Void> deleteSchool(@PathVariable Long id)
    {
        schoolService.deleteSchool(id);
        return ResponseEntity.noContent().build();
    }
}
