package com.gzhu.service.Impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.gzhu.mapper.StudentMapper;
import com.gzhu.pojo.ResultPage;
import com.gzhu.pojo.Student;
import com.gzhu.pojo.StudentOption;
import com.gzhu.pojo.StudentQueryString;
import com.gzhu.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentMapper studentMapper;

    @Override
    public ResultPage<Student> list(StudentQueryString studentQueryString) {
        // 分页参数
        PageHelper.startPage(studentQueryString.getPage(), studentQueryString.getPageSize());

        // 获取结果
        List<Student> studentList = studentMapper.list(studentQueryString);

        // 解析结果
        Page<Student> p = (Page<Student>) studentList;

        return new ResultPage<>(p.getTotal(), p.getResult());
    }

    @Override
    public void delete(List<Integer> ids) {
        studentMapper.delete(ids);
    }

    @Override
    public void addStudent(Student student) {
        student.setCreateTime(LocalDateTime.now());
        student.setUpdateTime(LocalDateTime.now());
        studentMapper.addStudent(student);
    }

    @Override
    public Student getById(Integer id) {
        return studentMapper.getById(id);
    }

    @Override
    public void updateStudent(Student student) {
        student.setUpdateTime(LocalDateTime.now());
        studentMapper.updateStudent(student);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void violation(Integer id, Integer score) {

        if (score <= 0) {
            throw new IllegalArgumentException("分数必须为正整数");
        }

        // 获取学生信息
        Student student = studentMapper.getById(id);

        // 修改学生信息：更新时间、违纪次数、违纪分数
        student.setUpdateTime(LocalDateTime.now());

        Integer nowCount = student.getViolationCount();
        student.setViolationCount(nowCount + 1);

        Integer nowScore = student.getViolationScore();
        student.setViolationScore(nowScore + score);

        studentMapper.updateStudent(student);

    }

    @Override
    public List<Map<String, Object>> studentDegree() {
        return studentMapper.studentDegree();
    }

    @Override
    public StudentOption studentCount() {
        List<Map<String, Object>> list = studentMapper.studentCount();

        List resClazzList = list.stream().map(clazz -> clazz.get("clazzList")).toList();
        List resClazzData = list.stream().map(clazz -> clazz.get("dataList")).toList();

        return new StudentOption(resClazzList, resClazzData);
    }
}
