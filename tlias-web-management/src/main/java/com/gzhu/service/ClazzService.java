package com.gzhu.service;

import com.gzhu.pojo.Clazz;
import com.gzhu.pojo.ClazzQueryString;
import com.gzhu.pojo.ResultPage;

import java.util.List;

public interface ClazzService {
    void addClazz(Clazz clazz);

    List<Clazz> findAll();

    ResultPage<Clazz> clazzList(ClazzQueryString clazzQueryString);

    void deleteById(Integer id);

    Clazz getById(Integer id);

    void updateClazz(Clazz clazz);
}
