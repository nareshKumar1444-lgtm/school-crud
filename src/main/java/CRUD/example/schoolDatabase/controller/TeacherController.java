package CRUD.example.schoolDatabase.controller;

import CRUD.example.schoolDatabase.dto.TeacherRequestDTO;
import CRUD.example.schoolDatabase.entity.Teachers;
import CRUD.example.schoolDatabase.service.TeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/teachers")
public class TeacherController {
    @Autowired
    private TeacherService teacherService;

    @GetMapping("/findAll")
    public List<Teachers> getAllTeachers()
    {
        return teacherService.getAllTeachers();
    }
    @GetMapping("/findBy/{id}")
    public ResponseEntity<Teachers> getTeacher(@PathVariable Long id)
    {
        return teacherService.getTeacherFindById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    @PostMapping("/save")
    public Teachers createTeacher(@RequestBody TeacherRequestDTO teacherRequestDTO)
    {
        return teacherService.createTeacher(teacherRequestDTO);
    }
    @PutMapping("/updateBy/{id}")
    public Teachers updateTeacher(@PathVariable Long id, @RequestBody TeacherRequestDTO teacherRequestDTO)
    {
        return teacherService.updateTeacher(id,teacherRequestDTO);
    }
    @DeleteMapping("deleteBy/{id}")
    public ResponseEntity<Void> deleteTeacher(@PathVariable Long id)
    {
        teacherService.DeleteTeacher(id);
        return ResponseEntity.noContent().build();
    }
}
