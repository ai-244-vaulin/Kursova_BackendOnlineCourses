package ua.opnu.labwork2;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import ua.opnu.labwork2.Enrollment;
import ua.opnu.labwork2.Instructor;
import ua.opnu.labwork2.Module;
import ua.opnu.labwork2.Student;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "courses")
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    @Column(columnDefinition = "TEXT")
    private String description;
    private String level;
    private LocalDate createdDate;

    @ManyToOne
    @JoinColumn(name = "instructor_id")
    @JsonIgnore
    private ua.opnu.labwork2.Instructor instructor;

    @OneToMany(mappedBy = "course", cascade = CascadeType.ALL)
    private List<ua.opnu.labwork2.Module> modules;

    @ManyToMany(mappedBy = "courses")
    @JsonIgnore
    private List<ua.opnu.labwork2.Student> students;

    @OneToMany(mappedBy = "course", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<ua.opnu.labwork2.Enrollment> enrollments;

    public Course() {}

    public Course(Long id, String title, String description, String level, LocalDate createdDate) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.level = level;
        this.createdDate = createdDate;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getLevel() { return level; }
    public LocalDate getCreatedDate() { return createdDate; }
    public void setTitle(String title) { this.title = title; }
    public void setDescription(String description) { this.description = description; }
    public void setLevel(String level) { this.level = level; }
    public void setCreatedDate(LocalDate createdDate) { this.createdDate = createdDate; }

    public ua.opnu.labwork2.Instructor getInstructor() { return instructor; }
    public void setInstructor(Instructor instructor) { this.instructor = instructor; }
    public List<ua.opnu.labwork2.Module> getModules() { return modules; }
    public void setModules(List<Module> modules) { this.modules = modules; }
    public List<ua.opnu.labwork2.Student> getStudents() { return students; }
    public void setStudents(List<Student> students) { this.students = students; }
    public List<ua.opnu.labwork2.Enrollment> getEnrollments() { return enrollments; }
    public void setEnrollments(List<Enrollment> enrollments) { this.enrollments = enrollments; }
}