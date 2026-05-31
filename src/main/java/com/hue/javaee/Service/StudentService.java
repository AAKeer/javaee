package com.hue.javaee.Service;

import com.hue.javaee.pojo.Student;

import java.util.List;

public interface StudentService {
    void add(Student stu);


    List<Student> selectAll();
}
