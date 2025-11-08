package com.neil.cruddemo.repositories;// InstructorDetailRepository.java
import com.neil.cruddemo.entity.InstructorDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

// We HIDE this so instructor details are only reachable via /instructors/{id}/detail
@RepositoryRestResource(exported = false)
public interface InstructorDetailRepository extends JpaRepository<InstructorDetail, Integer> { }
