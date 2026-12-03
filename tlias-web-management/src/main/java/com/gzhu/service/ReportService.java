package com.gzhu.service;

import com.gzhu.pojo.JobOption;

import java.util.List;
import java.util.Map;

public interface ReportService {
    JobOption getJobData();

    List<Map<String, Object>> getGenderData();

}
