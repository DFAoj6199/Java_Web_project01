package com.gzhu.controller;

import com.gzhu.pojo.Clazz;
import com.gzhu.pojo.Result;
import com.gzhu.service.ClazzService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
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
}
