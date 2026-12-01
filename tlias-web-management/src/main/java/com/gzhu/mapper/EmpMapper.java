package com.gzhu.mapper;

import com.gzhu.pojo.Emp;
import com.gzhu.pojo.EmpStringQuery;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;

import java.util.List;

@Mapper
public interface EmpMapper {

    /**
     * 原始方法
     */
//    @Select("select count(*) from emp left join dept on emp.dept_id = dept.id")
//    Long count();
//
//    @Select("select e.*, d.name deptName from emp e left join dept d on e.dept_id = d.id order by e.update_time desc limit #{start}, #{pageSize}")
//    List<Emp> list(Integer start, Integer pageSize);

    /**
     * 使用 PageHelper 插件
     */
    List<Emp> list(EmpStringQuery empStringQuery);

    @Options(useGeneratedKeys = true, keyProperty = "id")
    @Insert("insert into emp(username, name, gender, phone, job, salary, image, entry_date, dept_id, create_time, update_time) values" +
            "                (#{username}, #{name}, #{gender}, #{phone}, #{job}, #{salary}, #{image}, #{entryDate}, #{deptId}, #{createTime}, #{updateTime})")
    void insert(Emp emp);
}
