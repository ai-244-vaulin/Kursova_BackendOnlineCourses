package ua.opnu.labwork2;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/search")
public class SearchController {

    @GetMapping("/courses")
    public ResponseEntity<String> searchCourses() {
        return ResponseEntity.ok("GET /search/courses OK");
    }

    @GetMapping("/courses/advanced")
    public ResponseEntity<String> searchCoursesAdvanced() {
        return ResponseEntity.ok("GET /search/courses/advanced OK");
    }

    @GetMapping("/students")
    public ResponseEntity<String> searchStudents() {
        return ResponseEntity.ok("GET /search/students OK");
    }
}