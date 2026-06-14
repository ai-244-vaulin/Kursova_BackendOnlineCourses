package ua.opnu.labwork2;

import org.springframework.stereotype.Service;
import ua.opnu.labwork2.dto.*;
import ua.opnu.labwork2.exception.*;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CourseService {
    private final CourseRepository courseRepository;
    private final InstructorRepository instructorRepository;
    private final ModuleRepository moduleRepository;

    public CourseService(CourseRepository courseRepository, InstructorRepository instructorRepository, ModuleRepository moduleRepository) {
        this.courseRepository = courseRepository;
        this.instructorRepository = instructorRepository;
        this.moduleRepository = moduleRepository;
    }

    public CourseResponse create(CourseCreateRequest request) {
        Instructor instructor = instructorRepository.findById(request.instructorId())
                .orElseThrow(() -> new ResourceNotFoundException("Instructor not found"));
        Course course = new Course(null, request.title(), request.description(), request.level(), request.createdDate());
        course.setInstructor(instructor);
        return mapToResponse(courseRepository.save(course));
    }

    public CourseResponse findById(Long id) {
        return courseRepository.findById(id).map(this::mapToResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));
    }

    public List<CourseResponse> findAll() {
        return courseRepository.findAll().stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    public CourseResponse update(Long id, CourseUpdateRequest request) {
        Course existing = courseRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Course not found"));
        Instructor instructor = instructorRepository.findById(request.instructorId())
                .orElseThrow(() -> new ResourceNotFoundException("Instructor not found"));

        existing.setTitle(request.title());
        existing.setDescription(request.description());
        existing.setLevel(request.level());
        existing.setCreatedDate(request.createdDate());
        existing.setInstructor(instructor);
        return mapToResponse(courseRepository.save(existing));
    }

    public void delete(Long id) {
        if (!courseRepository.existsById(id)) throw new ResourceNotFoundException("Course not found");
        courseRepository.deleteById(id);
    }

    public List<CourseResponse> findByInstructorId(Long instructorId) {
        return courseRepository.findByInstructorId(instructorId).stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    public CourseResponse addModuleToCourse(Long courseId, Long moduleId) {
        Course course = courseRepository.findById(courseId).orElseThrow(() -> new ResourceNotFoundException("Course not found"));
        Module module = moduleRepository.findById(moduleId).orElseThrow(() -> new ResourceNotFoundException("Module not found"));
        module.setCourse(course);
        moduleRepository.save(module);
        return mapToResponse(course);
    }

    public void removeModuleFromCourse(Long courseId, Long moduleId) {
        Module module = moduleRepository.findById(moduleId).orElseThrow(() -> new ResourceNotFoundException("Module not found"));
        if (module.getCourse() != null && module.getCourse().getId().equals(courseId)) {
            module.setCourse(null);
            moduleRepository.save(module);
        }
    }

    public List<ModuleResponse> getCourseModules(Long courseId) {
        Course course = courseRepository.findById(courseId).orElseThrow(() -> new ResourceNotFoundException("Course not found"));
        return course.getModules().stream()
                .map(m -> new ModuleResponse(m.getId(), m.getTitle(), m.getDescription(), m.getOrderIndex(), m.getCourse().getId()))
                .collect(Collectors.toList());
    }

    public List<StudentResponse> getCourseStudents(Long courseId) {
        Course course = courseRepository.findById(courseId).orElseThrow(() -> new ResourceNotFoundException("Course not found"));
        return course.getStudents().stream()
                .map(s -> new StudentResponse(s.getId(), s.getFirstName(), s.getLastName(), s.getEmail(), s.getRegistrationDate()))
                .collect(Collectors.toList());
    }

    private CourseResponse mapToResponse(Course course) {
        return new CourseResponse(course.getId(), course.getTitle(), course.getDescription(), course.getLevel(),
                course.getCreatedDate(), course.getInstructor() != null ? course.getInstructor().getId() : null);
    }
}