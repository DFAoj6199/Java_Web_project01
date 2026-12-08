package com.gzhu.controller;

import com.gzhu.anno.Log;
import com.gzhu.pojo.Emp;
import com.gzhu.pojo.EmpStringQuery;
import com.gzhu.pojo.Result;
import com.gzhu.pojo.ResultPage;
import com.gzhu.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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

    @Log
    @PostMapping
    public Result save(@RequestBody Emp emp) {
        log.info("添加员工:{}", emp);
        empService.save(emp);
        return Result.success();
    }

    /**
     * 批量删除员工
     */
    @Log
    @DeleteMapping
    public Result delete(@RequestParam List<Integer> ids) {
        log.info("删除员工{}", ids);
        empService.deleteByIds(ids);
        return Result.success();
    }

    /**
     * 查询回显
     */
    @GetMapping("/{id}")
    public Result getInfo(@PathVariable Integer id) {
        log.info("查询回显：{}", id);
        Emp emp = empService.getById(id);
        return Result.success(emp);
    }

    /**
     * 更新信息
     */
    @Log
    @PutMapping
    public Result update(@RequestBody Emp emp) {
        log.info("更新信息：{}", emp);
        empService.update(emp);
        return Result.success();
    }

    /**
     * 查询全部员工
     */
    @GetMapping("/list")
    public Result findAll() {
        log.info("查询全部员工");
        List<Emp> list = empService.findAll();
        return Result.success(list);
    }
}
