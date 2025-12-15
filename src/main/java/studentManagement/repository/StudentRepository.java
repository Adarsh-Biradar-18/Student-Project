package studentManagement.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import studentManagement.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Integer>{

	//custom repository method query:
//	List<Student> findAllByCity(String city);
	
	//custom query method using positional parameter
//	@Query("select s from Student s where s.city=?1")
//	List<Student>getAllStudentsByCity(String city);
	
	
	//custom query method using named parameter
	@Query("select s from Student s where s.city=:studentCity")
	List<Student>getAllStudentsByCity(@Param("studentCity") String city);

	
	
}
