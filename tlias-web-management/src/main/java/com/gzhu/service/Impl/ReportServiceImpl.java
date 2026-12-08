package com.gzhu.service.Impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.gzhu.mapper.EmpMapper;
import com.gzhu.mapper.OperateLogMapper;
import com.gzhu.pojo.JobOption;
import com.gzhu.pojo.LogQueryString;
import com.gzhu.pojo.OperateLog;
import com.gzhu.pojo.ResultPage;
import com.gzhu.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ReportServiceImpl implements ReportService {

    @Autowired
    private EmpMapper empMapper;

    @Autowired
    private OperateLogMapper operateLogMapper;

    @Override
    public JobOption getJobData() {
        List<Map<String, Object>> lists = empMapper.getEmpJobData();

        List jobList = lists.stream().map(list -> list.get("pos")).toList();
        List dataList = lists.stream().map(list -> list.get("cnt")).toList();

        return new JobOption(jobList, dataList);
    }

    @Override
    public List<Map<String, Object>> getGenderData() {
        return empMapper.getEmpGenderData();
    }

    @Override
    public ResultPage<OperateLog> list(LogQueryString logQueryString) {
        PageHelper.startPage(logQueryString.getPage(), logQueryString.getPageSize());

        List<OperateLog> logList = operateLogMapper.list();

        Page<OperateLog> p = (Page<OperateLog>) logList;

        return new ResultPage<>(p.getTotal(), p.getResult());
    }
}
