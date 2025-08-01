package CRUD.example.schoolDatabase.controller;

import CRUD.example.schoolDatabase.dto.ClassRequestDTO;
import CRUD.example.schoolDatabase.entity.Classes;
import CRUD.example.schoolDatabase.service.ClassService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/classes")
public class ClassController {
    @Autowired
    private ClassService classService;

    @GetMapping("/findAll")
    public List<Classes> getAllClasses()
    {
        return classService.getAllClasses();
    }
    @GetMapping("/findBy/{id}")
    public ResponseEntity<Classes> getClassFindById(@PathVariable Long id)
    {
        return classService.getClassById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
    @PostMapping("/save")
    public Classes createClass(@RequestBody ClassRequestDTO classRequestDTO)
    {
        return classService.createClass(classRequestDTO);
    }
    @PutMapping("/updateBy/Id")
    public Classes updateClass(@PathVariable Long id, @RequestBody Classes classes)
    {
        return classService.updateClass(id,classes);
    }
    @DeleteMapping("/deleteBy/{id}")
    public ResponseEntity<Void> deleteClass(@PathVariable Long id)
    {
        classService.deleteClass(id);
        return ResponseEntity.noContent().build();
    }
}
