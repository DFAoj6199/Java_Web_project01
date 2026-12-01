package com.gzhu.controller;

import com.gzhu.pojo.Emp;
import com.gzhu.pojo.EmpStringQuery;
import com.gzhu.pojo.Result;
import com.gzhu.pojo.ResultPage;
import com.gzhu.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/emps")
@Slf4j
@RestController
public class EmpController {

    @Autowired
    private EmpService empService;

    @GetMapping
    public Result page(EmpStringQuery empStringQuery) {
        log.info("查询员工:{}",empStringQuery);
        ResultPage<Emp> rows = empService.page(empStringQuery);
        return Result.success(rows);
    }

    @PostMapping
    public Result save(@RequestBody Emp emp) {
        log.info("添加员工:{}", emp);
        empService.save(emp);
        return Result.success();
    }
}
