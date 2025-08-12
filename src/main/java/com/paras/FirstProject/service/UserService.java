package com.paras.FirstProject.service;


import com.paras.FirstProject.Model.Student;
import com.paras.FirstProject.Repository.Repo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.nio.file.attribute.UserPrincipalNotFoundException;
import java.util.List;
import java.util.Objects;

@Service
public class UserService {
    @Autowired
    Repo repo;

    public List<Student> getallstudent()
    {
        return repo.findAll();
    }

    public Student addUser(Student student) {
       repo.save(student);
       return student;

//        return "student is created ";

    }

    public String updateStudent(Student student, String name) throws UserPrincipalNotFoundException {
        Student student1=repo.findByName(name);
        if (student1==null)
        {
            throw new UserPrincipalNotFoundException("user not found");
        }
        else {
//            repo.save(student);
            student1.setName(student.getName());
            student1.setPhoneNo(student.getPhoneNo());
            student1.setAge(student.getAge());
            student1.setMarks(student.getMarks());
            repo.save(student1);
            return "updates successfully";
        }
    }

    public String deleteStudent(String name) throws UserPrincipalNotFoundException {
        Student student1=repo.findByName(name);
        if (student1==null)
        {
            throw  new UserPrincipalNotFoundException("no such user");

        }
        else {
            repo.delete(student1);
            return "deleted successfully";
        }

    }

    public Student getStudentByName(String name)
    {
       Student student1= repo.findByName(name);
        return Objects.requireNonNullElseGet(student1, () -> new Student(null, null, 0, 0));
    }

    public Student getStudentByPhone(String phoneNo) throws UserPrincipalNotFoundException {
      Student student1=  repo.findByPhoneNo(phoneNo);
      if (student1==null)
      {
          throw new UserPrincipalNotFoundException("not Student found ");
      }
      else {
          return student1;
      }

    }

    public Long getNoOfStudent() {
       long i= repo.count();
       return i;
    }

}
