package com.example.demo2;

import com.example.demo2.Student;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    ArrayList<Student> students = new ArrayList<>();
    @GetMapping
    public ArrayList<Student> getAllStudents() {
        return students;
    }
    @GetMapping("/{id}")
    public Object getStudentById(@PathVariable int id) {
        for (Student s : students) {
            if (s.getStudentId() == id) {
                return s;
            }
        }
        return "Student not found";
    }
    @GetMapping("/department")
    public ArrayList<Student> getStudentsByDepartment(
            @RequestParam String name) {
        ArrayList<Student> result = new ArrayList<>();
        for (Student s : students) {
            if (name != null && s.getDepartment() != null
                    && s.getDepartment().equalsIgnoreCase(name)) {
                result.add(s);
            }
        }
        return result;
    }
    @GetMapping("/search")
    public ArrayList<Student> searchByName(
            @RequestParam String name) {
        ArrayList<Student> result = new ArrayList<>();
        for (Student s : students) {
            if (name != null && s.getStudentName() != null
                    && s.getStudentName().equalsIgnoreCase(name)) {
                result.add(s);
            }
        }
        return result;
    }
    @GetMapping("/filter")
    public ArrayList<Student> filterByMarks(
            @RequestParam double minMarks) {
        ArrayList<Student> result = new ArrayList<>();
        for (Student s : students) {
            if (s.getMarks() > minMarks) {
                result.add(s);
            }
        }
        return result;
    }
    @PostMapping
    public String addStudent(@RequestBody Student student) {
        for (Student s : students) {
            if (s.getStudentId() == student.getStudentId()) {
                return "Student ID already exists";
            }
        }
        students.add(student);
        return "Student added successfully";
    }
    @PutMapping("/{id}")
    public String updateStudent(
            @PathVariable int id,
            @RequestBody Student updatedStudent) {
        for (Student s : students) {
            if (s.getStudentId() == id) {
                s.setStudentName(updatedStudent.getStudentName());
                s.setAge(updatedStudent.getAge());
                s.setGender(updatedStudent.getGender());
                s.setDepartment(updatedStudent.getDepartment());
                s.setEmail(updatedStudent.getEmail());
                s.setMarks(updatedStudent.getMarks());
                return "Student updated successfully";
            }
        }
        return "Student not found";
    }
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id) {
        for (Student s : students) {
            if (s.getStudentId() == id) {
                students.remove(s);
                return "Student deleted successfully";
            }
        }
        return "Student not found";
    }
    @GetMapping("/count")
    public int countStudents() {
        return students.size();
    }
    @GetMapping("/above90")
    public ArrayList<Student> getTopStudents() {
        ArrayList<Student> result = new ArrayList<>();
        for (Student s : students) {
            if (s.getMarks() > 90) {
                result.add(s);
            }
        }
        return result;
    }
    @GetMapping("/department-gender")
    public ArrayList<Student> searchByDepartmentAndGender(
            @RequestParam String department,
            @RequestParam String gender) {
        ArrayList<Student> result = new ArrayList<>();
        for (Student s : students) {
            if (department != null && gender != null
                    && s.getDepartment() != null
                    && s.getGender() != null
                    && s.getDepartment().equalsIgnoreCase(department)
                    && s.getGender().equalsIgnoreCase(gender)) {
                result.add(s);
            }
        }
        return result;
    }
    @GetMapping("/topper")
    public Object getTopper() {
        if (students.isEmpty()) {
            return "No students available";
        }
        Student topper = students.get(0);
        for (Student s : students) {
            if (s.getMarks() > topper.getMarks()) {
                topper = s;
            }
        }
        return topper;
    }
    @GetMapping("/average")
    public double getAverageMarks() {
        if (students.isEmpty()) {
            return 0;
        }
        double total = 0;
        for (Student s : students) {
            total += s.getMarks();
        }
        return total / students.size();
    }
}