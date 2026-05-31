package com.hue.javaee.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Teacher {

    public Integer id;
    public String name;
    public Integer age;
    public String gender;
    public String major;
    public Integer classes;
    public LocalDateTime creatTime;
    public LocalDateTime updateTime;
    public String message;

}
