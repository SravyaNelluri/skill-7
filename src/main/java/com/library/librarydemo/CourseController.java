package com.library.librarydemo;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/courses")
public class CourseController {

    @Autowired
    private CourseService courseService;

    // POST - Add Course
    @PostMapping("/add")
    public ResponseEntity<String> addCourse(@RequestBody Course course) {
        if (course.getTitle() == null || course.getTitle().isEmpty()) {
            return new ResponseEntity<>("Title cannot be empty!", HttpStatus.BAD_REQUEST);
        }
        String message = courseService.addCourse(course);
        return new ResponseEntity<>(message, HttpStatus.CREATED);
    }

    // GET - Get All Courses
    @GetMapping("/all")
    public ResponseEntity<List<Course>> getAllCourses() {
        List<Course> list = courseService.getAllCourses();
        if (list.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    // GET - Get Course by ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getCourseById(@PathVariable int id) {
        Course course = courseService.getCourseById(id);
        if (course == null) {
            return new ResponseEntity<>("Course not found!", HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(course, HttpStatus.OK);
    }

    // PUT - Update Course
    @PutMapping("/update/{id}")
    public ResponseEntity<String> updateCourse(@PathVariable int id,
                                               @RequestBody Course course) {
        String message = courseService.updateCourse(id, course);
        if (message == null) {
            return new ResponseEntity<>("Course not found!", HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(message, HttpStatus.OK);
    }

    // DELETE - Delete Course
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteCourse(@PathVariable int id) {
        String message = courseService.deleteCourse(id);
        if (message == null) {
            return new ResponseEntity<>("Course not found!", HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(message, HttpStatus.OK);
    }

    // GET - Search by Title
    @GetMapping("/search/{title}")
    public ResponseEntity<?> searchByTitle(@PathVariable String title) {
        List<Course> result = courseService.searchByTitle(title);
        if (result.isEmpty()) {
            return new ResponseEntity<>("No courses found with that title!",
                                         HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(result, HttpStatus.OK);
    }
}
