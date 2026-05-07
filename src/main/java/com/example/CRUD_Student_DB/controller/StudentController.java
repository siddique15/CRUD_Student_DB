package com.example.CRUD_Student_DB.controller;

import com.example.CRUD_Student_DB.model.Students;
import com.example.CRUD_Student_DB.service.ServiceStudent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {

    @Autowired
    ServiceStudent ServStudent;

    @GetMapping("students")
    public List<Students> getAllStudents(){
        List<Students> list =  ServStudent.getAllStudents();
        return list;
    }

    @PostMapping("students")
    public String addStudents(@RequestBody Students add){
        String res = ServStudent.addStudents(add);
        return res;
    }

    @PutMapping("students")
    public String updateStudents(@RequestBody Students update){
        String res =  ServStudent.updateStudents(update);
        return res;
    }

    @DeleteMapping("students")
    public String deleteStudents(@RequestBody Students update){
        String res =  ServStudent.deleteStudents(update);
        return res;
    }

    @GetMapping("students/{id}")
    public ResponseEntity getAllStudents(@PathVariable("id") Integer id){
        return ServStudent.getStudentsById(id);

    }

    @GetMapping("students/address/{address}")
    public List<Students> findByAddress(@PathVariable("address") String location){
       return ServStudent.findByAddress(location);
    }

    @PostMapping("students/getByGenderAndAddress")
    public List<Students> getByGenderAndAddress(@RequestParam("gender") String gender, @RequestParam("address") String location){
        return ServStudent.getByGenderAndAddress(gender,location);
    }
}
