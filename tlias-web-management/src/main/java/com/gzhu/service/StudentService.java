package com.gzhu.service;

import com.gzhu.pojo.ResultPage;
import com.gzhu.pojo.Student;
import com.gzhu.pojo.StudentOption;
import com.gzhu.pojo.StudentQueryString;

import java.util.List;
import java.util.Map;

public interface StudentService {
    ResultPage<Student> list(StudentQueryString studentQueryString);

    void delete(List<Integer> ids);

    void addStudent(Student student);

    Student getById(Integer id);

    void updateStudent(Student student);

    void violation(Integer id, Integer score);

    List<Map<String, Object>> studentDegree();

    StudentOption studentCount();
}
