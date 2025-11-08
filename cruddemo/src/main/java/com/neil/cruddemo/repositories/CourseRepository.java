package com.neil.cruddemo.repositories;// CourseRepository.java
import com.neil.cruddemo.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import java.util.List;

@RepositoryRestResource(path = "courses", collectionResourceRel = "courses")
public interface CourseRepository extends JpaRepository<Course, Integer> {

    // list courses for a given instructor (works also via /instructors/{id}/courses)
    List<Course> findByInstructorId(Integer instructorId);
}
