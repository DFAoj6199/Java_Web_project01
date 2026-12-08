package com.gzhu.controller;

import com.gzhu.pojo.LogQueryString;
import com.gzhu.pojo.OperateLog;
import com.gzhu.pojo.Result;
import com.gzhu.pojo.ResultPage;
import com.gzhu.service.ReportService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
public class LogController {
    @Autowired
    private ReportService reportService;

    /**
     * 日志列表查询
     */
    @GetMapping("/log/page")
    public Result list(LogQueryString logQueryString) {
        log.info("日志列表查询:{}", logQueryString);
        ResultPage<OperateLog> resultPage = reportService.list(logQueryString);
        return Result.success(resultPage);
    }
}
