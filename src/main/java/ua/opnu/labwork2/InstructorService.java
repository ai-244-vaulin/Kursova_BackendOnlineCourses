package ua.opnu.labwork2;

import org.springframework.stereotype.Service;
import ua.opnu.labwork2.dto.*;
import ua.opnu.labwork2.exception.*;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class InstructorService {
    private final InstructorRepository repository;

    public InstructorService(InstructorRepository repository) { this.repository = repository; }

    public InstructorResponse create(InstructorCreateRequest request) {
        if (repository.existsByEmail(request.email())) {
            throw new DuplicateResourceException("Instructor with email " + request.email() + " already exists"); // [cite: 47, 60]
        }
        Instructor instructor = new Instructor(null, request.firstName(), request.lastName(), request.email(), request.specialization());
        return mapToResponse(repository.save(instructor));
    }

    public List<InstructorResponse> findAll() {
        return repository.findAll().stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    public InstructorResponse findById(Long id) {
        return repository.findById(id).map(this::mapToResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Instructor not found with id: " + id)); // [cite: 46]
    }

    public InstructorResponse update(Long id, InstructorUpdateRequest request) {
        Instructor existing = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Instructor not found"));
        if (repository.existsByEmailAndIdNot(request.email(), id)) {
            throw new DuplicateResourceException("Email already in use"); // [cite: 47]
        }
        existing.setFirstName(request.firstName());
        existing.setLastName(request.lastName());
        existing.setEmail(request.email());
        existing.setSpecialization(request.specialization());
        return mapToResponse(repository.save(existing));
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) throw new ResourceNotFoundException("Instructor not found");
        repository.deleteById(id);
    }

    private InstructorResponse mapToResponse(Instructor instructor) {
        return new InstructorResponse(instructor.getId(), instructor.getFirstName(), instructor.getLastName(), instructor.getEmail(), instructor.getSpecialization());
    }
}