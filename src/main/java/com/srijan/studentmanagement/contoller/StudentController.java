package com.srijan.studentmanagement.contoller;
import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.srijan.studentmanagement.dto.StudentDTO;
import com.srijan.studentmanagement.entity.Student;
import com.srijan.studentmanagement.service.StudentService;

@RestController
public class StudentController {
	private final StudentService studentService;

	public StudentController(StudentService studentService) {
	    this.studentService = studentService;
	}
	
	@GetMapping("/students")
	public ResponseEntity<List<Student>> getAllStudents() {

	    List<Student> students = studentService.getAllStudents();

	    return ResponseEntity.ok(students);
	}
	
	@GetMapping("/students/{id}")
	public ResponseEntity<StudentDTO> getStudentById(@PathVariable int id) {

	    StudentDTO student = studentService.getStudentById(id);

	    return ResponseEntity.ok(student);
	}
	
	@PostMapping("/students")
	public ResponseEntity<Student> addStudent(@RequestBody Student student) {
	    
		Student savedStudent = studentService.addStudent(student);
		return ResponseEntity.status(HttpStatus.CREATED).body(savedStudent);
	}
	
	@PutMapping("/students/{id}")
	public ResponseEntity<Student>  updateStudent(@PathVariable int id, @RequestBody Student student) {
		 Student updatedStudent = studentService.updateStudent(id, student);

		   

		    return ResponseEntity.ok(updatedStudent);
	}
	@DeleteMapping("/students/{id}")
	public ResponseEntity<Void> deleteStudent(@PathVariable int id) {
	    studentService.deleteStudent(id);
	    return ResponseEntity.noContent().build();
	}
}
