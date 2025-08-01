package CRUD.example.schoolDatabase.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
@JsonIgnoreProperties({"teachers","classes"})
public class School {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String address;

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    @OneToMany(mappedBy = "school", cascade = CascadeType.ALL)
    private List<Teachers> teachers;
    public List<Teachers> getTeachers() {
        return teachers;
    }
    public void setTeachers(List<Teachers> teachers) {
        this.teachers = teachers;
    }



    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    @OneToMany(mappedBy = "school",cascade = CascadeType.ALL)
    private List<Classes> classes;
}
