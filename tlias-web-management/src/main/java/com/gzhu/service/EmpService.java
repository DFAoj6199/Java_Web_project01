package com.gzhu.service;

import com.gzhu.pojo.Emp;
import com.gzhu.pojo.EmpStringQuery;
import com.gzhu.pojo.LoginInfo;
import com.gzhu.pojo.ResultPage;

import java.util.List;

public interface EmpService {
    ResultPage<Emp> page(EmpStringQuery empStringQuery);

    void save(Emp emp);

    void deleteByIds(List<Integer> ids);

    Emp getById(Integer id);

    void update(Emp emp);

    List<Emp> findAll();

    LoginInfo login(Emp emp);
}
