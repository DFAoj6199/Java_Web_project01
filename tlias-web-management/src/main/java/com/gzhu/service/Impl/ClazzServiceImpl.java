package com.gzhu.service.Impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.gzhu.exception.CannotDeleteClazzException;
import com.gzhu.mapper.ClazzMapper;
import com.gzhu.pojo.Clazz;
import com.gzhu.pojo.ClazzQueryString;
import com.gzhu.pojo.ResultPage;
import com.gzhu.service.ClazzService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ClazzServiceImpl implements ClazzService {

    private ClazzMapper clazzMapper;
    public ClazzServiceImpl(ClazzMapper clazzMapper) {
        this.clazzMapper = clazzMapper;
    }

    @Override
    public void addClazz(Clazz clazz) {
        clazz.setCreateTime(LocalDateTime.now());
        clazz.setUpdateTime(LocalDateTime.now());
        clazzMapper.addClazz(clazz);
    }

    @Override
    public List<Clazz> findAll() {
        return clazzMapper.findAll();
    }

    @Override
    public ResultPage<Clazz> clazzList(ClazzQueryString clazzQueryString) {
        PageHelper.startPage(clazzQueryString.getPage(), clazzQueryString.getPageSize());

        List<Clazz> result = clazzMapper.clazzList(clazzQueryString);

        Page<Clazz> page = (Page<Clazz>) result;

        return new ResultPage<>(page.getTotal(), result);
    }

    @Override
    public void deleteById(Integer id) {
        if (clazzMapper.checkExist(id)) {
            throw new CannotDeleteClazzException("此班级存在学生，无法删除");
        }
        clazzMapper.deleteById(id);
    }

    @Override
    public Clazz getById(Integer id) {
        return clazzMapper.getById(id);
    }

    @Override
    public void updateClazz(Clazz clazz) {
        clazz.setUpdateTime(LocalDateTime.now());
        clazzMapper.updateClazz(clazz);
    }
}
