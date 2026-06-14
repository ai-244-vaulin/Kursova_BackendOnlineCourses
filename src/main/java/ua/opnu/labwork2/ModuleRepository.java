package ua.opnu.labwork2;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ModuleRepository extends JpaRepository<Module, Long> {
    boolean existsByCourseIdAndOrderIndex(Long courseId, Integer orderIndex);
}
