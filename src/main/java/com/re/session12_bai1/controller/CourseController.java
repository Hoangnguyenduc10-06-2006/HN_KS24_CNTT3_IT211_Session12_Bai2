package com.re.session12_bai1.controller;

import com.re.session12_bai1.model.entity.Course;
import com.re.session12_bai1.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
public class CourseController {
    private static final Logger log = LoggerFactory.getLogger(CourseController.class);
    private final CourseService courseService;


    @GetMapping
    public ResponseEntity<List<Course>> getAll() {
        log.info("[CourseController] - Executing getAll() at GET /api/courses");
        return ResponseEntity.ok(courseService.getAllCourses());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Course> getById(@PathVariable Long id) {
        log.info("[CourseController] - Executing getById() at GET /api/courses/{}", id);

        if (id < 0) {
            throw new RuntimeException("ID khóa học không được là số âm!");
        }

        return courseService.getCourseById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Course> create(@RequestBody Course course) {
        log.info("[CourseController] - Executing create() at POST /api/courses");
        try {

            if (course.getCourseName() == null || course.getCourseName().isEmpty()) {
                throw new RuntimeException("Tên khóa học không được để trống!");
            }
            Course created = courseService.createCourse(course);
            return new ResponseEntity<>(created, HttpStatus.CREATED);
        } catch (RuntimeException e) {
            log.error("[CourseController] - Lỗi xử lý tạo khóa học: {}", e.getMessage(), e);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Course> update(@PathVariable Long id, @RequestBody Course course) {
        log.info("[CourseController] - Executing update() at PUT /api/courses/{}", id);
        return courseService.updateCourse(id, course)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        log.info("[CourseController] - Executing delete() at DELETE /api/courses/{}", id);
        if (courseService.deleteCourse(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}