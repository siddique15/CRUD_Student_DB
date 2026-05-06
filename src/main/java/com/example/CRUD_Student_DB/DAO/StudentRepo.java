package com.example.CRUD_Student_DB.DAO;

import com.example.CRUD_Student_DB.model.Students;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface StudentRepo extends JpaRepository<Students, Integer> {
}
