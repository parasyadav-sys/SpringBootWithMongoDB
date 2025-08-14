package com.paras.FirstProject.Model;


import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document
public class Student {
    @Id
    private ObjectId studId;
    private String name;
   private String phoneNo;
   private Integer age;
    private Integer marks;

    public Student(String name, String phoneNo, Integer age, Integer marks) {
        this.name = name;
        this.phoneNo = phoneNo;
        this.age = age;
        this.marks = marks;
    }

    public Student() {
    }

    public ObjectId getStudId() {
        return studId;
    }

    public void setStudId(ObjectId studId) {
        this.studId = studId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhoneNo() {
        return phoneNo;
    }

    public void setPhoneNo(String phoneNo) {
        this.phoneNo = phoneNo;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public Integer getMarks() {
        return marks;
    }

    public void setMarks(Integer marks) {
        this.marks = marks;
    }
}
//{
//        "name": "dhruv",
//        "phoneNo": 986845,
//        "age": 21,
//        "marks": 98
//        }