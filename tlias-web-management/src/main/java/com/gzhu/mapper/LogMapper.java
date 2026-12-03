package com.gzhu.mapper;

import com.gzhu.pojo.log;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface LogMapper {

    @Select("select * from log")
    List<log> list();
}
