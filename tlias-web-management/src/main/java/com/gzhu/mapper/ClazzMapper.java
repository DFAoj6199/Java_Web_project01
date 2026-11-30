package com.gzhu.mapper;

import com.gzhu.pojo.Clazz;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface ClazzMapper {

    @Update("insert into clazz(name, room, begin_date, end_date, master_id, subject, create_time, update_time) values " +
            "(#{name}, #{room}, #{beginDate}, #{endDate}, #{masterId} ,#{subject}, #{createTime}, #{updateTime})")
    void addClazz(Clazz clazz);

    @Select("select id, name, room, begin_date, end_date, master_id, subject, create_time, update_time from clazz")
    List<Clazz> findAll();

}
