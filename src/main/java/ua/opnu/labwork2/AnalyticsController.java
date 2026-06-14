package ua.opnu.labwork2;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/analytics")
public class AnalyticsController {

    @GetMapping("/courses/count")
    public ResponseEntity<String> getCoursesCount() {
        return ResponseEntity.ok("GET /analytics/courses/count OK");
    }

    @GetMapping("/students/count")
    public ResponseEntity<String> getStudentsCount() {
        return ResponseEntity.ok("GET /analytics/students/count OK");
    }

    @GetMapping("/enrollments/active")
    public ResponseEntity<String> getActiveEnrollments() {
        return ResponseEntity.ok("GET /analytics/enrollments/active OK");
    }

    @GetMapping("/enrollments/completed")
    public ResponseEntity<String> getCompletedEnrollments() {
        return ResponseEntity.ok("GET /analytics/enrollments/completed OK");
    }

    @GetMapping("/courses/by-level")
    public ResponseEntity<String> getCoursesByLevel() {
        return ResponseEntity.ok("GET /analytics/courses/by-level OK");
    }
}