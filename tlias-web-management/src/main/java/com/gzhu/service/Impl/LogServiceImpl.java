package com.gzhu.service.Impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.gzhu.mapper.LogMapper;
import com.gzhu.pojo.LogQueryString;
import com.gzhu.pojo.ResultPage;
import com.gzhu.pojo.log;
import com.gzhu.service.LogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LogServiceImpl implements LogService {

    @Autowired
    private LogMapper logMapper;

    @Override
    public ResultPage<log> list(LogQueryString logQueryString) {
        PageHelper.startPage(logQueryString.getPage(), logQueryString.getPageSize());

        List<log> logList = logMapper.list();

        Page<log> p = (Page<log>) logList;
        return new ResultPage<>(p.getTotal(), p.getResult());
    }
}
