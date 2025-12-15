package studentManagement.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import studentManagement.dto.ResponseStructure;
import studentManagement.entity.Subject;
import studentManagement.service.SubjectService;

@RestController
@RequestMapping("/subject")
public class SubjectController {
	
	@Autowired
	private SubjectService subjectService;

	@PostMapping("/save") //http://localhost:8090/subject/save
	public ResponseEntity<ResponseStructure<Subject>> createSubject(@RequestBody Subject subject){
		return new ResponseEntity<ResponseStructure<Subject>>(subjectService.createSubject(subject),HttpStatus.CREATED);
	}
	
}
