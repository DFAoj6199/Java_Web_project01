package com.gzhu.service;

import com.gzhu.pojo.Clazz;

import java.util.List;

public interface ClazzService {
    void addClazz(Clazz clazz);

    List<Clazz> findAll();
}
