package com.paras.FirstProject.controller;

import com.paras.FirstProject.Model.Student;
import com.paras.FirstProject.Repository.Repo;
import com.paras.FirstProject.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.nio.file.attribute.UserPrincipalNotFoundException;
import java.util.List;
@Tag(name = "students",description = "student API")
@RestController
@RequestMapping("/Student")
public class Entity
{
    @Autowired
    UserService userService;
//    Repo repo;

    @GetMapping("/all")
    @Operation(description = "Get List of all students ",summary = "Get List of all students ")
    public List<Student> getallstudent()
    {
        return userService.getallstudent();
//        return repo.findAll();
    }
    @GetMapping("/name/{name}")
    @Operation(description = "Get student by Name",summary ="Get student by Name" )
    public Student getStudentByName(@PathVariable String name )
    {
        return userService.getStudentByName(name);
    }

    @GetMapping("/phone/{phoneNo}")
    @Operation(description = "Get student by Phone Number ",summary ="Get student by Phone Number " )
    public Student getStudentByPhone(@PathVariable String phone) throws UserPrincipalNotFoundException {
        return userService.getStudentByPhone(phone);
    }

    @GetMapping()
    @Operation(description = "Number of studnets ",summary ="Number of studnets " )
    public long getNoOfStudent()
    {
        return userService.getNoOfStudent();
    }

    @PostMapping("/add")
    @Operation(description = "Add new Student ",summary = "Add new Student " )
    public Student CreateStudent(@RequestBody Student student)
    {
        return userService.addUser(student);
//        return repo.save(student);
    }

    @PutMapping("/update/{name}")
    @Operation(description = "update existing student",summary = "update existing student" )
    public String updateStudent(@RequestBody Student student,@PathVariable String name) throws UserPrincipalNotFoundException {
        return userService.updateStudent(student,name);

    }

    @DeleteMapping("/delete/{name}")
    @Operation(description = "Delete student by name ",summary ="Delete student by name " )
    public String deleteStudent(@PathVariable String name ) throws UserPrincipalNotFoundException {
        return userService.deleteStudent(name);
    }

}

//{
//        "name": "dhruv",
//        "phoneNo": 986845,
//        "age": 21,
//        "marks": 98
//        }
