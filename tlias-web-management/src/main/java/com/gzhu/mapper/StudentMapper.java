package com.gzhu.mapper;

import com.gzhu.pojo.Student;
import com.gzhu.pojo.StudentQueryString;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

@Mapper
public interface StudentMapper {
    List<Student> list(StudentQueryString studentQueryString);

    void delete(List<Integer> ids);

    void addStudent(Student student);

    @Select("select * from stu where id = #{id}")
    Student getById(Integer id);

    void updateStudent(Student student);

    List<Map<String, Object>> studentDegree();

    @Select("select c.name clazzList, count(s.id) dataList from clazz c left join stu s on s.clazz_id = c.id group by c.id order by dataList")
    List<Map<String, Object>> studentCount();
}
