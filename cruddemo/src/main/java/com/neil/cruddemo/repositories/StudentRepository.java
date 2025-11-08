package com.neil.cruddemo.repositories;// StudentRepository.java
import com.neil.cruddemo.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import java.util.List;

@RepositoryRestResource(path = "students", collectionResourceRel = "students")
public interface StudentRepository extends JpaRepository<Student, Integer> {

    // all students enrolled in a given course
    List<Student> findByCoursesId(Integer courseId);
}
