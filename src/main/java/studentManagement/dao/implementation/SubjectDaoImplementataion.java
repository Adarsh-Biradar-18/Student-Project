package studentManagement.dao.implementation;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import studentManagement.dao.SubjectDao;
import studentManagement.entity.Subject;
import studentManagement.repository.SubjectRepository;

@Repository
public class SubjectDaoImplementataion implements SubjectDao{
	
	@Autowired
	private SubjectRepository subjectRepository;

	@Override
	public Subject createSubject(Subject subject) {
		return subjectRepository.save(subject);
	}

	@Override
	public List<Subject> getSubjectsByIds(List<Integer> list) {		
		return subjectRepository.getSubjectsByIDs(list);
	}

}
