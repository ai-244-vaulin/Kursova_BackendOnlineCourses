package ua.opnu.labwork2;

import org.springframework.stereotype.Service;
import ua.opnu.labwork2.dto.*;
import ua.opnu.labwork2.exception.*;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EnrollmentService {
    private final EnrollmentRepository repository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public EnrollmentService(EnrollmentRepository repository, StudentRepository studentRepository, CourseRepository courseRepository) {
        this.repository = repository;
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    public EnrollmentResponse create(EnrollmentCreateRequest request) {
        if (repository.existsByStudentIdAndCourseId(request.studentId(), request.courseId())) {
            throw new CourseEnrollmentException("Student is already enrolled in this course"); // [cite: 48, 62]
        }
        Student student = studentRepository.findById(request.studentId()).orElseThrow(() -> new ResourceNotFoundException("Student not found"));
        Course course = courseRepository.findById(request.courseId()).orElseThrow(() -> new ResourceNotFoundException("Course not found"));

        if (request.completionDate() != null && request.completionDate().isBefore(request.enrollmentDate())) {
            throw new BadRequestException("Completion date cannot be before enrollment date"); // [cite: 24]
        }

        Enrollment enrollment = new Enrollment(null, request.enrollmentDate(), request.completionDate(), request.progress());
        enrollment.setStudent(student);
        enrollment.setCourse(course);
        return mapToResponse(repository.save(enrollment));
    }

    public EnrollmentResponse updateProgress(Long id, EnrollmentProgressUpdateRequest request) {
        Enrollment existing = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Enrollment not found"));
        existing.setProgress(request.progress());
        return mapToResponse(repository.save(existing));
    }

    public EnrollmentResponse findById(Long id) {
        return repository.findById(id).map(this::mapToResponse).orElseThrow(() -> new ResourceNotFoundException("Enrollment not found"));
    }

    public List<EnrollmentResponse> findAll() {
        return repository.findAll().stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) throw new ResourceNotFoundException("Enrollment not found");
        repository.deleteById(id);
    }

    private EnrollmentResponse mapToResponse(Enrollment e) {
        return new EnrollmentResponse(e.getId(), e.getStudent().getId(), e.getCourse().getId(), e.getEnrollmentDate(), e.getCompletionDate(), e.getProgress());
    }
}