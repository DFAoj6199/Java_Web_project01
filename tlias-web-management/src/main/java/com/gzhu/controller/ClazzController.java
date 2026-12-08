package com.gzhu.controller;

import com.gzhu.anno.Log;
import com.gzhu.pojo.Clazz;
import com.gzhu.pojo.ClazzQueryString;
import com.gzhu.pojo.Result;
import com.gzhu.pojo.ResultPage;
import com.gzhu.service.ClazzService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RequestMapping("/clazzs")
@RestController
public class ClazzController {

    private ClazzService clazzService;
    public ClazzController(ClazzService clazzService) {
        this.clazzService = clazzService;
    }

    /**
     * 添加班级
     */
    @Log
    @PostMapping
    public Result addClazz(@RequestBody Clazz clazz) {
        log.info("添加班级{}，{}教室", clazz.getName(), clazz.getRoom());
        clazzService.addClazz(clazz);
        return Result.success();
    }

    @GetMapping("/list")
    public Result findAll() {
        log.info("查询所有班级");
        List<Clazz> clazzes = clazzService.findAll();
        return Result.success(clazzes);
    }

    /**
     * 班级列表查询
     */
    @GetMapping
    public Result clazzList(ClazzQueryString clazzQueryString) {
        log.info("班级列表查询");
        ResultPage<Clazz> resultPage = clazzService.clazzList(clazzQueryString);
        return Result.success(resultPage);
    }

    /**
     * 删除班级
     */
    @Log
    @DeleteMapping("/{id}")
    public Result deleteById(@PathVariable Integer id) {
        log.info("删除班级：{}", id);
        clazzService.deleteById(id);
        return Result.success();
    }

    /**
     * 根据ID查询班级
     */
    @GetMapping("/{id}")
    public Result getById(@PathVariable Integer id) {
        log.info("查询班级：{}", id);
        Clazz clazz = clazzService.getById(id);
        return Result.success(clazz);
    }

    /**
     * 更新班级数据
     */
    @Log
    @PutMapping
    public Result update(@RequestBody Clazz clazz) {
        log.info("修改班级：{}", clazz);
        clazzService.updateClazz(clazz);
        return Result.success();
    }
}
