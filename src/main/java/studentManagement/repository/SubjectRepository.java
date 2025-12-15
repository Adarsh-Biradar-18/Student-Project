package studentManagement.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import studentManagement.entity.Subject;

public interface SubjectRepository extends JpaRepository<Subject, Integer> {

	@Query("select s from Subject s where s.id IN ?1")
	List<Subject>getSubjectsByIDs(List<Integer>list);
}
