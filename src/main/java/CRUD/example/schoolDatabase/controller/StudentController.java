package CRUD.example.schoolDatabase.controller;

import CRUD.example.schoolDatabase.dto.StudentRequestDTO;
import CRUD.example.schoolDatabase.entity.Students;
import CRUD.example.schoolDatabase.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {
    @Autowired
    private StudentService studentService;

    @GetMapping("/findAll")
    public List<Students> getAllstudents()
    {
        return studentService.getAllStudents();
    }
    @GetMapping("/findBy/{id}")
    public ResponseEntity<Students> getStudent(@PathVariable Long id)
    {
        return studentService.getStudentFindById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    @PostMapping("/save")
    public Students createStudent(@RequestBody StudentRequestDTO studentRequestDTO)
    {
        return studentService.createStudent(studentRequestDTO);
    }
    @PutMapping("/updateBy/{id}")
    public Students updateStudent(@PathVariable Long id, @RequestBody Students updateStudent)
    {
        return studentService.updateStudent(id,updateStudent);
    }
    @DeleteMapping("/deleteBy/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id)
    {
        studentService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }
}
