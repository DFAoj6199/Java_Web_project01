package com.gzhu.service;

import com.gzhu.pojo.JobOption;
import com.gzhu.pojo.LogQueryString;
import com.gzhu.pojo.OperateLog;
import com.gzhu.pojo.ResultPage;

import java.util.List;
import java.util.Map;

public interface ReportService {
    JobOption getJobData();

    List<Map<String, Object>> getGenderData();

    ResultPage<OperateLog> list(LogQueryString logQueryString);
}
