package ua.opnu.labwork2;

import org.springframework.stereotype.Service;
import ua.opnu.labwork2.dto.*;
import ua.opnu.labwork2.exception.*;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentService {
    private final StudentRepository repository;

    public StudentService(StudentRepository repository) { this.repository = repository; }

    public StudentResponse create(StudentCreateRequest request) {
        if (repository.existsByEmail(request.email())) {
            throw new DuplicateResourceException("Student email already exists");
        }
        Student student = new Student(null, request.firstName(), request.lastName(), request.email(), request.registrationDate());
        return mapToResponse(repository.save(student));
    }

    public StudentResponse findById(Long id) {
        return repository.findById(id).map(this::mapToResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));
    }

    public List<StudentResponse> findAll() {
        return repository.findAll().stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    public StudentResponse update(Long id, StudentUpdateRequest request) {
        Student existing = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Student not found"));
        if (repository.existsByEmailAndIdNot(request.email(), id)) {
            throw new DuplicateResourceException("Email already exists");
        }
        existing.setFirstName(request.firstName());
        existing.setLastName(request.lastName());
        existing.setEmail(request.email());
        existing.setRegistrationDate(request.registrationDate());
        return mapToResponse(repository.save(existing));
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) throw new ResourceNotFoundException("Student not found");
        repository.deleteById(id);
    }

    public List<CourseResponse> getStudentCourses(Long studentId) {
        Student student = repository.findById(studentId).orElseThrow(() -> new ResourceNotFoundException("Student not found"));
        return student.getCourses().stream()
                .map(c -> new CourseResponse(c.getId(), c.getTitle(), c.getDescription(), c.getLevel(), c.getCreatedDate(), c.getInstructor().getId()))
                .collect(Collectors.toList());
    }

    private StudentResponse mapToResponse(Student student) {
        return new StudentResponse(student.getId(), student.getFirstName(), student.getLastName(), student.getEmail(), student.getRegistrationDate());
    }
}