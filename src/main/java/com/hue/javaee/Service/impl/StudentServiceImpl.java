package com.hue.javaee.Service.impl;

import com.hue.javaee.Mapper.StudentMapper;
import com.hue.javaee.Service.StudentService;
import com.hue.javaee.pojo.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentMapper studentMapper;

    @Override
    public void add(Student stu) {
        studentMapper.add(stu);
    }

    @Override
    public List<Student> selectAll() {
        List<Student> students = studentMapper.selectAll();
        return students;
    }
}
