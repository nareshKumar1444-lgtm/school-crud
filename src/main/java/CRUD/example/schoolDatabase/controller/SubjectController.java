package CRUD.example.schoolDatabase.controller;

import CRUD.example.schoolDatabase.dto.SubjectRequestDTO;
import CRUD.example.schoolDatabase.entity.Subjects;
import CRUD.example.schoolDatabase.service.SubjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/subjects")
public class SubjectController {
    @Autowired
    private SubjectService subjectService;

    @GetMapping("/findAll")
    public List<Subjects> getAllSubjects()
    {
        return subjectService.getAllSubjects();
    }
    @GetMapping("/findBy/{id}")
    public ResponseEntity<Subjects> getSubjectById(@PathVariable Long id)
    {
        return subjectService.getSubjectFindById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    @PostMapping("/save")
    public Subjects createSubject(@RequestBody SubjectRequestDTO subjectRequestDTO)
    {
        return subjectService.createSubject(subjectRequestDTO);
    }
    @PutMapping("/updateBy/{id}")
    public Subjects updateSubject(@PathVariable Long id, @RequestBody Subjects subjects)
    {
        return subjectService.updateSubject(id,subjects);
    }
    @DeleteMapping("/deleteBy/{id}")
    public ResponseEntity<Void> deleteSubject(@PathVariable long id)
    {
        subjectService.deleteSubject(id);
        return ResponseEntity.noContent().build();
    }
}
