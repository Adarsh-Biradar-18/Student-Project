package studentManagement.service;

import java.io.IOException;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import studentManagement.dto.ResponseStructure;
import studentManagement.entity.Student;

public interface StudentService {
	
	ResponseStructure<Student> createStudent(Student student);

	ResponseStructure<Student> getStudentById(int id);

	ResponseStructure<List<Student>> getAllStudents();

	ResponseStructure<Student> updateStudent(Student student, int id);

	void deleteStudent(int id);
	
	ResponseStructure<List<Student>>getAllStudentsByCity(String city);
	
	ResponseStructure<Student>assignSubjects(List<Integer> subjectId,int studentId);
	
	String uploadImage(int id,MultipartFile file) throws IOException;
	
	byte[] fetchImage(int id) throws IOException;

}