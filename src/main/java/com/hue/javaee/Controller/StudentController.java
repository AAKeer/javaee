package com.hue.javaee.Controller;

import com.hue.javaee.Service.StudentService;
import com.hue.javaee.Service.impl.StudentServiceImpl;
import com.hue.javaee.pojo.Result;
import com.hue.javaee.pojo.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Conditional;
import org.springframework.jdbc.datasource.init.ScriptUtils;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {
    @Autowired
    private StudentService studentService;

    @PostMapping("/add")
    public Result addStudent(@RequestBody Student stu){
        studentService.add(stu);
        return Result.success();
    }

    @GetMapping("/selectall")
    public Result<List<Student>> selectAll(){
        List<Student> students = studentService.selectAll();
        return Result.success(students);
    }
}
