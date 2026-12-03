package com.gzhu.controller;

import com.gzhu.pojo.Result;
import com.gzhu.pojo.ResultPage;
import com.gzhu.pojo.Student;
import com.gzhu.pojo.StudentQueryString;
import com.gzhu.service.StudentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    StudentService studentService;

    /**
     * 学员列表查询
     */
    @GetMapping
    public Result list(StudentQueryString studentQueryString) {
        log.info("学员列表查询");
        ResultPage<Student> resultPage = studentService.list(studentQueryString);
        return Result.success(resultPage);
    }

    /**
     * 批量删除学生
     */
    @DeleteMapping("/{ids}")
    public Result delete(@PathVariable List<Integer> ids) {
        log.info("批量删除学生：{}", ids);
        studentService.delete(ids);
        return Result.success();
    }

    /**
     * 添加学员
     */
    @PostMapping
    public Result addStudent(@RequestBody Student student) {
        log.info("添加学生{}", student);
        studentService.addStudent(student);
        return Result.success();
    }

    /**
     * 根据ID查询学员
     */
    @GetMapping("/{id}")
    public Result getById(@PathVariable Integer id) {
        log.info("根据id {} 查询学员", id);
        Student student = studentService.getById(id);
        return Result.success(student);
    }

    /**
     * 修改学生信息
     */
    @PutMapping
    public Result updateStudent(@RequestBody Student student) {
        log.info("修改学生信息：{}", student);
        studentService.updateStudent(student);
        return Result.success();
    }

    /**
     * 违纪处理
     */
    @PutMapping("/violation/{id}/{score}")
    public Result violation(@PathVariable Integer id, @PathVariable Integer score) {
        log.info("{}号学生违纪扣分{}", id, score);
        studentService.violation(id, score);
        return Result.success();
    }

}
