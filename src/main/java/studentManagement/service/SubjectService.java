package studentManagement.service;

import studentManagement.dto.ResponseStructure;
import studentManagement.entity.Subject;

public interface SubjectService {
	ResponseStructure<Subject>createSubject(Subject subject);
}
