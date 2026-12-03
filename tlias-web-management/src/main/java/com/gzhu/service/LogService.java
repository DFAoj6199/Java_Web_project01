package com.gzhu.service;

import com.gzhu.pojo.LogQueryString;
import com.gzhu.pojo.ResultPage;
import com.gzhu.pojo.log;

public interface LogService {
    ResultPage<log> list(LogQueryString logQueryString);
}
