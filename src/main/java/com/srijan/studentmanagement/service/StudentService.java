package com.srijan.studentmanagement.service;

import java.util.List;
import com.srijan.studentmanagement.exceptions.StudentNotFoundException;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.srijan.studentmanagement.dto.StudentDTO;
import com.srijan.studentmanagement.entity.Student;
import com.srijan.studentmanagement.repository.StudentRepository;
@Service
public class StudentService {
	private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }
    
    // Get all students
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Get student by ID
//    public Optional<Student> getStudentById(int id) {
//        return studentRepository.findById(id);
//    }
    // Get Student by id using DTO
    public StudentDTO getStudentById(int id) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(
                        "Student not found with ID: " + id
                ));

        StudentDTO studentDTO = new StudentDTO(
                student.getName(),
                student.getEmail()
        );

        return studentDTO;
    }
    // Add a new student
    public Student addStudent(Student student) {
        return studentRepository.save(student);
    }

    // Delete student by ID
    public void deleteStudent(int id) {
    	
    	if (!studentRepository.existsById(id)) {
            throw new StudentNotFoundException(
                "Student not found with ID: " + id
            );
        }
        studentRepository.deleteById(id);
    }
    
    //Update student
    public Student updateStudent(int id, Student updatedStudent) {
    	Optional<Student> optionalStudent = studentRepository.findById(id);
    	
    	if(optionalStudent.isPresent()) {
    		Student existingStudent = optionalStudent.get();
    		existingStudent.setName(updatedStudent.getName());
    		existingStudent.setAge(updatedStudent.getAge());
    		existingStudent.setEmail(updatedStudent.getEmail());
    		
    		return studentRepository.save(existingStudent);
    	}
    	
    	 throw new StudentNotFoundException(
    		        "Student not found with ID: " + id
    		    );
    	
    }
    
    
}
