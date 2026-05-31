package com.hue.javaee.Mapper;

import com.hue.javaee.pojo.Student;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Service;

import java.util.List;

@Mapper
public interface StudentMapper {
    // 纯注解版（最简单，直接复制用）
    @Insert("INSERT INTO javaee.student(name, age, gender, major, classes, message) " +
            "VALUES(#{name}, #{age}, #{gender}, #{major}, #{classes}, #{message})")
    void add(Student student);

    @Select("select * from javaee.student")
    List<Student> selectAll();

}
