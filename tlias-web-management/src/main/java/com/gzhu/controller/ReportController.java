package com.gzhu.controller;

import com.gzhu.pojo.JobOption;
import com.gzhu.pojo.Result;
import com.gzhu.pojo.StudentOption;
import com.gzhu.service.ReportService;
import com.gzhu.service.StudentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@Slf4j
@RequestMapping("/report")
@RestController
public class ReportController {

    @Autowired
    private ReportService reportService;

    @Autowired
    private StudentService studentService;

    /**
     * 员工职位人数统计
     */
    @GetMapping("/empJobData")
    public Result getJobData() {
        log.info("员工职位人数统计");
        JobOption jobOption = reportService.getJobData();
        return Result.success(jobOption);
    }

    /**
     * 员工性别统计
     */
    @GetMapping("/empGenderData")
    public Result getGenderData() {
        log.info("员工性别统计");
        List<Map<String, Object>> list = reportService.getGenderData();
        return Result.success(list);
    }

    /**
     * 学员学历统计
     */
    @GetMapping("/studentDegreeData")
    public Result studentDegree() {
        log.info("学员学历统计");
        List<Map<String, Object>> list = studentService.studentDegree();
        return Result.success(list);
    }

    /**
     * 班级人数统计
     */
    @GetMapping("/studentCountData")
    public Result studentCount() {
        log.info("班级人数统计");
        StudentOption studentOption = studentService.studentCount();
        return Result.success(studentOption);
    }
}
