package com.library.librarydemo;

import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class CourseService {

    private List<Course> courseList = new ArrayList<>();

    // Add Course
    public String addCourse(Course course) {
        courseList.add(course);
        return "Course added successfully!";
    }

    // Get All Courses
    public List<Course> getAllCourses() {
        return courseList;
    }

    // Get Course by ID
    public Course getCourseById(int id) {
        for (Course c : courseList) {
            if (c.getCourseId() == id) {
                return c;
            }
        }
        return null;
    }

    // Update Course
    public String updateCourse(int id, Course updatedCourse) {
        for (Course c : courseList) {
            if (c.getCourseId() == id) {
                c.setTitle(updatedCourse.getTitle());
                c.setDuration(updatedCourse.getDuration());
                c.setFee(updatedCourse.getFee());
                return "Course updated successfully!";
            }
        }
        return null;
    }

    // Delete Course
    public String deleteCourse(int id) {
        for (Course c : courseList) {
            if (c.getCourseId() == id) {
                courseList.remove(c);
                return "Course deleted successfully!";
            }
        }
        return null;
    }

    // Search by Title
    public List<Course> searchByTitle(String title) {
        List<Course> result = new ArrayList<>();
        for (Course c : courseList) {
            if (c.getTitle().toLowerCase().contains(title.toLowerCase())) {
                result.add(c);
            }
        }
        return result;
    }
}