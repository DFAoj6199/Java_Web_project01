package com.gzhu.mapper;

import com.gzhu.pojo.Clazz;
import com.gzhu.pojo.ClazzQueryString;
import org.apache.ibatis.annotations.Delete;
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

    List<Clazz> clazzList(ClazzQueryString clazzQueryString);

    @Delete("delete from clazz where id = #{id}")
    void deleteById(Integer id);

    @Select("select * from clazz where id = #{id}")
    Clazz getById(Integer id);

    void updateClazz(Clazz clazz);

    @Select("select exists(select 1 from stu where clazz_id = #{id})")
    boolean checkExist(Integer id);
}
