package com.gzhu.controller;

import com.gzhu.anno.Log;
import com.gzhu.pojo.Dept;
import com.gzhu.pojo.Result;
import com.gzhu.service.DeptService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// 使用slf4j注释代替 private static final Logger log = LoggerFactory.getLogger(DeptController.class);
@Slf4j
@RequestMapping("/depts")
@RestController
public class DeptController {

    //private static final Logger log = LoggerFactory.getLogger(DeptController.class);

    @Autowired
    private DeptService deptService;

    @GetMapping
    public Result list() {
        List<Dept> res = deptService.findAll();
        log.info("查询所有部门");
        return Result.success(res);
    }

    // 根据id删除数据
    // 获取参数方式一：原始 HttpServletRequest
//    @DeleteMapping("/depts")
//    public Result deleteByID(HttpServletRequest request) {
//        String idStr = request.getParameter("id");
//        Integer id = Integer.parseInt(idStr);
//        return Result.success(idStr);
//    }

    /**
     * 方式二：使用@RequestParam注解，参数 required 默认为 true ，即不传参数将会报错
     */
//    @DeleteMapping("/depts")
//    public Result deleteByID(@RequestParam("id") Integer getID) {
//        return Result.success(getID + "");
//    }

    /**
     * 方式三：当传来的参数名与参数列表中参数名相同时，可以省略@RequestParama注解(推荐)
     */
    @Log
    @DeleteMapping
    public Result deleteByID(Integer id) {
        deptService.deleteByID(id);
        log.info("删除部门ID为：{}", id); // 等价于 log.info("删除部门ID为：" + id);
        return Result.success();
    }

    /**
     * 接收 json 请求：使用 @RequestBody 注解, 需要参数与接收类中有相同名字的属性
     * POST(增) 与 PUT(改) 请求
     */
    @Log
    @PostMapping
    public Result add(@RequestBody Dept dept) {
        deptService.add(dept);
        log.info("添加部门：{}", dept);
        return Result.success();
    }

    /**
     * 路径变量：使用@PathVariable 注解，如果大括号内与参数相同则可以省略注解内参数的填写
     */
    @GetMapping("/{id}")
    public Result findByID(@PathVariable Integer id) {
        Dept dept = deptService.findByID(id);
        log.info("通过ID:{}查询部门", id);
        return Result.success(dept);
    }

    /**
     * 根据 id 修改数据，接收 name 参数
     */
    @Log
    @PutMapping
    public Result updateByID(@RequestBody Dept dept) {
        deptService.updateByID(dept);
        log.info("更新{}数据", dept);
        return Result.success();
    }

}
