package CRUD.example.schoolDatabase.dto;

public class StudentRequestDTO {
    private String name;
    private int age;
    private Long classId;
//    private Long schoolId;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public Long getClassId() {
        return classId;
    }

    public void setClassId(Long classId) {
        this.classId = classId;
    }

}
