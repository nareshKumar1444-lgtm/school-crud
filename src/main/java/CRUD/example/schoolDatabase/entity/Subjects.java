package CRUD.example.schoolDatabase.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

import lombok.Data;

@Entity
@Data
//@JsonIgnoreProperties({"teachers","classes"})
public class Subjects {
    @Id
    @GeneratedValue
    private Long Id;

    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Teachers getTeachers() {
        return teachers;
    }

    public void setTeachers(Teachers teachers) {
        this.teachers = teachers;
    }

    public Long getId() {
        return Id;
    }

    public void setId(Long id) {
        Id = id;
    }

    public Classes getClasses() {
        return classes;
    }

    public void setClasses(Classes classes) {
        this.classes = classes;
    }

    @ManyToOne
    @JoinColumn(name = "teacher_id")
    private Teachers teachers;
    @ManyToOne
    @JoinColumn(name = "class_id")
    private Classes classes;
}
