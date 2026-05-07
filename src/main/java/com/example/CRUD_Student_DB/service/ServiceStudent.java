package com.example.CRUD_Student_DB.service;

import com.example.CRUD_Student_DB.DAO.StudentRepo;
import com.example.CRUD_Student_DB.model.Students;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceStudent {

    @Autowired
    StudentRepo StudentRepo;

    public List<Students> getAllStudents() {
        List<Students> allList = StudentRepo.findAll();
        return allList;
    }

    public String addStudents(Students add) {
        int id = add.getRollNo();
        if (StudentRepo.findById(id).isPresent()) {
            return "Student already exists !...";
        }
        StudentRepo.save(add);
        return "Student added successfully !...";
    }

    public String updateStudents(Students update) {
        int id = update.getRollNo();
        if (StudentRepo.findById(id).isEmpty()) {
            return "Student not found !...";
        }
        StudentRepo.save(update);
        return "Student updated successfully !...";
    }

    public String deleteStudents(Students delete) {
        int id = delete.getRollNo();
        if (StudentRepo.findById(id).isPresent()) {
            StudentRepo.delete(delete);
            return "Student deleted successfully !...";
        } else{
            return "Student Not Found !...";
        }

    }

    public ResponseEntity getStudentsById(int id) {
        try {
            Students student = StudentRepo.findById(id).orElse(null);
            if(student == null){
                return ResponseEntity.status(200).body("Student Not Found !...");
            } else {
                return ResponseEntity.ok(student);
            }
        } catch (Exception e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }

    public List<Students> findByAddress(String location) {
        return StudentRepo.findByAddress(location);
    }

    public List<Students> getByGenderAndAddress(String gender, String location) {
        return StudentRepo.getByGenderAndAddress(gender,location);
    }
}
