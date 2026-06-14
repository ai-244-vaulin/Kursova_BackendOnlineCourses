package ua.opnu.labwork2;

import org.springframework.stereotype.Service;
import ua.opnu.labwork2.dto.*;
import ua.opnu.labwork2.exception.*;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ModuleService {
    private final ModuleRepository repository;
    private final CourseRepository courseRepository;

    public ModuleService(ModuleRepository repository, CourseRepository courseRepository) {
        this.repository = repository;
        this.courseRepository = courseRepository;
    }

    public ModuleResponse create(ModuleCreateRequest request) {
        Course course = courseRepository.findById(request.courseId())
                .orElseThrow(() -> new ResourceNotFoundException("Course not found")); // [cite: 61]
        if (repository.existsByCourseIdAndOrderIndex(request.courseId(), request.orderIndex())) {
            throw new ModuleOrderException("Module with this orderIndex already exists in this course"); // [cite: 49, 63]
        }
        Module module = new Module(null, request.title(), request.description(), request.orderIndex());
        module.setCourse(course);
        return mapToResponse(repository.save(module));
    }

    public ModuleResponse findById(Long id) {
        return repository.findById(id).map(this::mapToResponse).orElseThrow(() -> new ResourceNotFoundException("Module not found"));
    }

    public List<ModuleResponse> findAll() {
        return repository.findAll().stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    public ModuleResponse update(Long id, ModuleUpdateRequest request) {
        Module existing = repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Module not found"));
        Course course = courseRepository.findById(request.courseId()).orElseThrow(() -> new ResourceNotFoundException("Course not found"));

        existing.setTitle(request.title());
        existing.setDescription(request.description());
        existing.setOrderIndex(request.orderIndex());
        existing.setCourse(course);
        return mapToResponse(repository.save(existing));
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) throw new ResourceNotFoundException("Module not found");
        repository.deleteById(id);
    }

    private ModuleResponse mapToResponse(Module m) {
        return new ModuleResponse(m.getId(), m.getTitle(), m.getDescription(), m.getOrderIndex(), m.getCourse() != null ? m.getCourse().getId() : null);
    }
}