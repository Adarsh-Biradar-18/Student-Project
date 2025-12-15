package studentManagement.dao;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

import org.springframework.web.multipart.MultipartFile;

import studentManagement.entity.Student;
import studentManagement.entity.Subject;

public interface StudentDao {

	Student createStudent(Student student); 
	
	Optional<Student>getStudentById(int id);
	
	List<Student>getAllStudents();
	
	Student updateStudent(Student student);
	
	void deleteStudent(Student student);
	
	List<Student>getAllStudentsByCity(String city);
	
	Student assignSubjects(List<Subject> subjects,Student student);
	
	String uploadImage(Student student,MultipartFile file)throws IOException;
	
}
