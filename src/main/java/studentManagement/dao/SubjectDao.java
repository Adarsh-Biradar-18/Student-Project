package studentManagement.dao;

import java.util.List;

import studentManagement.entity.Subject;

public interface SubjectDao {

	Subject createSubject(Subject subject);
	
	List<Subject> getSubjectsByIds(List<Integer>list);
}
