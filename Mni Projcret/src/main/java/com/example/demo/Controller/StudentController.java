
package com.example.demo.Controller;

import java.util.ArrayList;

import org.springframework.web.bind.annotation.*;

import com.example.demo.Model.StudentEntity;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    // Temporary in-memory storage
    private ArrayList<StudentEntity> students = new ArrayList<>();

    // 1. GET - Display all students
    @GetMapping
    public ArrayList<StudentEntity> getAllStudents() {
        return students;
    }

    // 2. GET - Search student by ID
    @GetMapping("/{id}")
    public Object getStudentById(@PathVariable int id) {

        for (StudentEntity s : students) {
            if (s.getStudentId() == id) {
                return s;
            }
        }

        return "Student not found!";
    }

    // 3. GET - Search students by department
    @GetMapping("/department")
    public ArrayList<StudentEntity> getByDepartment(
            @RequestParam String name) {

        ArrayList<StudentEntity> result = new ArrayList<>();

        for (StudentEntity s : students) {
            if (s.getDepartment().equalsIgnoreCase(name)) {
                result.add(s);
            }
        }

        return result;
    }

    // 4. GET - Search students by name
    @GetMapping("/search")
    public ArrayList<StudentEntity> searchByName(
            @RequestParam String name) {

        ArrayList<StudentEntity> result = new ArrayList<>();

        for (StudentEntity s : students) {
            if (s.getStudentName().equalsIgnoreCase(name)) {
                result.add(s);
            }
        }

        return result;
    }

    // 5. GET - Filter students by minimum marks
    @GetMapping("/filter")
    public ArrayList<StudentEntity> filterByMarks(
            @RequestParam double minMarks) {

        ArrayList<StudentEntity> result = new ArrayList<>();

        for (StudentEntity s : students) {
            if (s.getMarks() >= minMarks) {
                result.add(s);
            }
        }

        return result;
    }

    // 6. POST - Add a new student
    @PostMapping
    public String addStudent(@RequestBody StudentEntity student) {

        for (StudentEntity s : students) {
            if (s.getStudentId() == student.getStudentId()) {
                return "Student ID already exists!";
            }
        }

        students.add(student);

        return "Student added successfully!";
    }

    // 7. PUT - Update student details
    @PutMapping("/{id}")
    public String updateStudent(
            @PathVariable int id,
            @RequestBody StudentEntity updatedStudent) {

        for (StudentEntity s : students) {

            if (s.getStudentId() == id) {

                s.setStudentName(updatedStudent.getStudentName());
                s.setAge(updatedStudent.getAge());
                s.setGender(updatedStudent.getGender());
                s.setDepartment(updatedStudent.getDepartment());
                s.setEmail(updatedStudent.getEmail());
                s.setMarks(updatedStudent.getMarks());

                return "Student updated successfully!";
            }
        }

        return "Student not found!";
    }

    // 8. DELETE - Delete student by ID
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id) {

        for (StudentEntity s : students) {

            if (s.getStudentId() == id) {
                students.remove(s);
                return "Student deleted successfully!";
            }
        }

        return "Student not found!";
    }
}
