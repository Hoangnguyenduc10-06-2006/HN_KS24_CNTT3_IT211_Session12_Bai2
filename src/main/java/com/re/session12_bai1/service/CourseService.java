package com.re.session12_bai1.service;


import com.re.session12_bai1.model.entity.Course;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CourseService {
    private static final Logger log = LoggerFactory.getLogger(CourseService.class);
    private final List<Course> courses = new ArrayList<>();
    private long currentId = 1;

    public List<Course> getAllCourses() {
        return courses;
    }

    public Optional<Course> getCourseById(Long id) {
        Optional<Course> course = courses.stream().filter(c -> c.getId().equals(id)).findFirst();
        if (course.isEmpty()) {
            log.warn("Course với ID {} không tồn tại trong hệ thống!", id);
        }
        return course;
    }

    public Course createCourse(Course course) {
        course.setId(currentId++);
        courses.add(course);
        log.info("Tạo mới khóa học thành công: [ID: {}, Name: {}]", course.getId(), course.getCourseName());
        return course;
    }

    public Optional<Course> updateCourse(Long id, Course updatedCourse) {
        Optional<Course> existingCourse = getCourseById(id);
        if (existingCourse.isPresent()) {
            Course course = existingCourse.get();
            course.setCourseName(updatedCourse.getCourseName());
            course.setInstructor(updatedCourse.getInstructor());
            course.setDurationHours(updatedCourse.getDurationHours());
            course.setFee(updatedCourse.getFee());
            log.info("Cập nhật khóa học thành công: [ID: {}]", id);
            return Optional.of(course);
        }

        return Optional.empty();
    }

    public boolean deleteCourse(Long id) {
        Optional<Course> course = getCourseById(id);
        if (course.isPresent()) {
            courses.remove(course.get());
            log.info("Xóa khóa học thành công: [ID: {}]", id);
            return true;
        }
        return false;
    }
}
