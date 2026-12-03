package com.gzhu.controller;

import com.gzhu.pojo.LogQueryString;
import com.gzhu.pojo.Result;
import com.gzhu.pojo.ResultPage;
import com.gzhu.pojo.log;
import com.gzhu.service.LogService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/log")
public class LogController {

    @Autowired
    private LogService logService;

    /**
     * 日志列表查询
     */
    @GetMapping("/page")
    public Result list(LogQueryString logQueryString) {
        log.info("日志列表查询：{}", logQueryString);
        ResultPage<log> logResultPage = logService.list(logQueryString);
        return Result.success(logResultPage);
    }
}
