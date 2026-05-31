package com.hue.javaee.pojo;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student {
    private Integer id;              // 主键ID
    private String name;             // 姓名
    private Integer age;             // 年龄
    private String gender;           // 性别
    private String major;            // 专业
    private Integer classes;         // 班级
    private LocalDateTime createTime; // 创建时间
    private LocalDateTime updateTime; // 更新时间
    private String message;          // 备注信息
}
