package studentManagement.controller;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import studentManagement.dto.ResponseStructure;
import studentManagement.entity.Student;
import studentManagement.service.StudentService;

@Tag(name="Student controller",description="Operations related to student management")
@RestController
@RequestMapping("/student")
public class StudentController {
	
	@Autowired
	private StudentService studentService;
		
	@Operation(summary="Create a student")
	@ApiResponses(value= {
			@ApiResponse(responseCode="201",description="Student Created Sucessfully"),
			@ApiResponse(responseCode="500",description="Internal Server error"),
			@ApiResponse(responseCode="405",description="Method Arguments invalid"),
			@ApiResponse(responseCode="400",description="Bad Request")
	})
	
	@PostMapping("/save") //http://localhost:8090/student/save
	public ResponseEntity<ResponseStructure<Student>>createStudent(@RequestBody Student student){
		ResponseStructure<Student>response=studentService.createStudent(student);
		return new ResponseEntity<ResponseStructure<Student>>(response,HttpStatus.CREATED);
	}
	

	@Operation(summary="Fetches a Student")
	@ApiResponses(value= {
			@ApiResponse(responseCode="302",description="Student found"),
			@ApiResponse(responseCode="404",description="Student with ID does not exist"),
			@ApiResponse(responseCode="400",description="Bad Request")
	})
	
	@GetMapping("/get/id/{id}")//GET http://localhost:8090/student/get/id/2
	public ResponseEntity<ResponseStructure<Student>> getStudentById(@PathVariable int id){
		ResponseStructure<Student> response=studentService.getStudentById(id);
		return new ResponseEntity<ResponseStructure<Student>>(response,HttpStatus.FOUND);
	}	
	
	@GetMapping("/getAll") //http://localhost:8090/student/getAll
	public ResponseEntity<ResponseStructure<List<Student>>> getAllStudents(){
		return ResponseEntity.ok(studentService.getAllStudents());
	}
	
	@PutMapping("/update/id/{id}") //http://localhost:8090/student/update/id/3
	public ResponseEntity<ResponseStructure<Student>> updateStudent(@RequestBody Student updateStudent,@PathVariable int id){
		ResponseStructure<Student> response=studentService.updateStudent(updateStudent, id);
		return new ResponseEntity<ResponseStructure<Student>>(response,HttpStatus.OK);
	}
	
	@DeleteMapping("/delete/id/{id}") //http://localhost:8090/student/delete/id/4
	public ResponseEntity<Object>deleteStudent(@PathVariable int id){
		studentService.deleteStudent(id);
		return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	}	
	
	@GetMapping("/city") //http://localhost:8090/student/city?city=Banglore
	public ResponseEntity<ResponseStructure<List<Student>>>getAllStudentsById(@RequestParam String city){
		return ResponseEntity.ok(studentService.getAllStudentsByCity(city));
	}

	@PutMapping("/assignSubjects/studentId/{studentId}")//
	public ResponseEntity<ResponseStructure<Student>>assignSubjects(@RequestParam List<Integer>subjectId,@PathVariable int studentId){
		return ResponseEntity.ok(studentService.assignSubjects(subjectId, studentId));
	}
	
	@PatchMapping("/uploadImage/id/{id}")
	public ResponseEntity<String>uploadImage(@PathVariable int id,@RequestParam MultipartFile file) throws IOException{
		String message=studentService.uploadImage(id,file);
		return ResponseEntity.ok(message);
	}
	
	@GetMapping(value="/fetchImage/id/{id}",produces=MediaType.IMAGE_JPEG_VALUE)
	public ResponseEntity<byte[]>fetchImage(@PathVariable int id) throws IOException{
		byte[] image=studentService.fetchImage(id);
		return ResponseEntity.ok(image);
	}
	
}
