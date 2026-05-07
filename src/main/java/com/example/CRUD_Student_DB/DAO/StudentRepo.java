package com.example.CRUD_Student_DB.DAO;

import com.example.CRUD_Student_DB.model.Students;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface StudentRepo extends JpaRepository<Students, Integer> {
    List<Students> findByAddress(String location);

    @Query(value = "SELECT * FROM students WHERE gender = :gender AND address = :location", nativeQuery = true)
    List<Students> getByGenderAndAddress(@Param("gender") String gender,
                                         @Param("location") String location);
}
