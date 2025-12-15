package studentManagement.service.implementataion;

import java.io.IOException;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import studentManagement.dao.StudentDao;
import studentManagement.dao.SubjectDao;
import studentManagement.dto.ResponseStructure;
import studentManagement.entity.Student;
import studentManagement.entity.Subject;
import studentManagement.exception.StudentNotFoundException;
import studentManagement.service.StudentService;

@Service //this annotated class has business logic of project;
public class StudentServiceImplementataion implements StudentService{
	
	@Autowired
	private StudentDao studentDao;
	
	@Autowired
	private SubjectDao subjectDao;
	
	@Override
	public ResponseStructure<Student> createStudent(Student student) {
		Student savedStudent=studentDao.createStudent(student);
		ResponseStructure<Student> response=new ResponseStructure<Student>();
		response.setData(savedStudent);
		response.setMessage("Student Successfully Created");
		response.setStatusCode(HttpStatus.CREATED.value());
		return response;
	}

	@Override
	public ResponseStructure<Student> getStudentById(int id) {
		Optional<Student> student=studentDao.getStudentById(id);
		if(student.isPresent()) {
			ResponseStructure<Student> response=new ResponseStructure<>();
			response.setData(student.get());
			response.setMessage("Student found");
			response.setStatusCode(HttpStatus.FOUND.value());
			return response;
		}
	else {
		throw new StudentNotFoundException("Student with id"+id+"not found");
		}
	}

	@Override
	public ResponseStructure<List<Student>>getAllStudents(){
		ResponseStructure<List<Student>> response=new ResponseStructure<>();
		List<Student>students=studentDao.getAllStudents();
		response.setData(students);
		if(students.size()==0) {
			response.setMessage("No students");
		}else {
			response.setMessage("Students found");
		}
		response.setStatusCode(HttpStatus.OK.value());
		return response;
	}


	@Override
	public ResponseStructure<Student> updateStudent(Student student, int id) {
		Optional<Student>existingData=studentDao.getStudentById(id);
		Student existingStudent=existingData.get();
		if(existingData.isPresent()) {
			existingStudent.setBooldGroup(student.getBooldGroup());
			existingStudent.setCity(student.getCity());
			existingStudent.setCollege(student.getCollege());
			existingStudent.setGender(student.getGender());
			existingStudent.setName(student.getName());
			
			Student updateStudent=studentDao.updateStudent(existingStudent);
			ResponseStructure<Student>response=new ResponseStructure<>();
			response.setData(updateStudent);
			response.setMessage("Student Updated");
			response.setStatusCode(HttpStatus.OK.value());
			return response;
		}
		else {
			throw new StudentNotFoundException("Student with ID: "+id+" does not exist");
		}
		
	}

	@Override
	public void deleteStudent(int id) {
		Optional<Student>optionalStudent=studentDao.getStudentById(id);
		if(optionalStudent.isPresent()) {
			studentDao.deleteStudent(optionalStudent.get());
		}
		else {
			throw new StudentNotFoundException("Student with ID: "+id+"deos not exist");
		}
	}

	@Override
	public ResponseStructure<List<Student>> getAllStudentsByCity(String city) {
		ResponseStructure<List<Student>> response=new ResponseStructure<>();
		List<Student>students=studentDao.getAllStudentsByCity(city);
		response.setData(students);
		response.setMessage(students.size()==0 ? "No students found in this city":"Students found");
		response.setStatusCode(HttpStatus.OK.value());
		return response;
	}

	@Override
	public ResponseStructure<Student> assignSubjects(List<Integer> subjectId, int studentId) {
		Optional<Student> existingStudent=studentDao.getStudentById(studentId);
		List<Subject>subjects=subjectDao.getSubjectsByIds(subjectId);
		Student student=studentDao.assignSubjects(subjects, existingStudent.get());
		ResponseStructure<Student>response=new ResponseStructure<>();
		response.setData(student);
		response.setMessage("Subjects assigned");
		response.setStatusCode(HttpStatus.OK.value());
		return response;
	}

	@Override
	public String uploadImage(int id, MultipartFile file) throws IOException {
		Optional<Student>student=studentDao.getStudentById(id);
		if(student.isPresent()) {
			return studentDao.uploadImage(student.get(),file);
		}else {
			throw new StudentNotFoundException("Studnet with ID: "+id+"not found");
		}
	}

	@Override
	public byte[] fetchImage(int id) throws IOException {
		Optional<Student>student=studentDao.getStudentById(id);
		if(student.isPresent()) {
			byte[] image=student.get().getImage();
			if(image==null || image.length==0) {
				throw new NoSuchElementException("Image not found");
			}
			else {
				return image;
			}
		}
		else {
			throw new StudentNotFoundException("Student with ID: "+id+"not found");
		}

	}
	
}
