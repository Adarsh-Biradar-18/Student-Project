package studentManagement.service.implementataion;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import studentManagement.dao.SubjectDao;
import studentManagement.dto.ResponseStructure;
import studentManagement.entity.Subject;
import studentManagement.service.SubjectService;

@Service
public class SubjectServiceImplementation implements SubjectService{
	
	@Autowired
	private SubjectDao subjectDao;

	@Override
	public ResponseStructure<Subject> createSubject(Subject subject) {
		ResponseStructure<Subject> response = new ResponseStructure<> ();
		response.setData(subjectDao.createSubject(subject));
		response.setMessage("Subject created");
		response.setStatusCode(HttpStatus.CREATED.value());
		return response;
	}

}
