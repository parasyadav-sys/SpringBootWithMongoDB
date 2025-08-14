package com.paras.FirstProject.Repository;

import com.paras.FirstProject.Model.Student;
//import org.springframework.data.jpa.repository.JpaRepository;
import com.paras.FirstProject.Model.users;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface Repo extends MongoRepository<Student, ObjectId>
{

//    Student findByUserName(String name);

    Student findByName(String name);

    Student findByPhoneNo(String phoneNo);


}
