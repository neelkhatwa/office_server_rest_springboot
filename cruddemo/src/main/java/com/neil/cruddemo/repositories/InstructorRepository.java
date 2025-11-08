package com.neil.cruddemo.repositories;// InstructorRepository.java
import com.neil.cruddemo.entity.Instructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

@RepositoryRestResource(path = "instructors", collectionResourceRel = "instructors")
public interface InstructorRepository extends JpaRepository<Instructor, Integer> { }
