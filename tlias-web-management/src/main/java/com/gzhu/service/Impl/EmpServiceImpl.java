package com.gzhu.service.Impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.gzhu.mapper.EmpExprMapper;
import com.gzhu.mapper.EmpMapper;
import com.gzhu.pojo.*;
import com.gzhu.service.EmpService;
import com.gzhu.utils.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class EmpServiceImpl implements EmpService {

    @Autowired
    private EmpMapper empMapper;

    @Autowired
    private EmpExprMapper empExprMapper;


//    @Override
//    public ResultPage<Emp> page(Integer page, Integer pageSize) {
//        Long count = empMapper.count();
//        Integer start = (page - 1) * pageSize;
//        List<Emp> rows = empMapper.list(start, pageSize);
//        return new ResultPage(count, rows);
//    }

    /**
     * 使用 PageHelper 插件
     */
    public ResultPage<Emp> page(EmpStringQuery empStringQuery) {
        // 1. 设置分页参数
        PageHelper.startPage(empStringQuery.getPage(), empStringQuery.getPageSize());

        // 2. 执行
        List<Emp> result = empMapper.list(empStringQuery);

        // 3. 解析
        Page<Emp> p = (Page<Emp>) result;

        return new ResultPage<Emp>(p.getTotal(), p.getResult());
    }

    @Transactional(rollbackFor = {Exception.class}) // 无论什么异常都会rollback，原本是只会回滚运行时异常
    @Override
    public void save(Emp emp) {
            // 1.保存基础信息
            emp.setCreateTime(LocalDateTime.now());
            emp.setUpdateTime(LocalDateTime.now());
            empMapper.insert(emp);

            Integer empId = emp.getId();

            // 2.保存工作经历
            List<EmpExpr> exprList = emp.getExprList();

            if (!CollectionUtils.isEmpty(exprList)) {
                exprList.forEach(empExpr -> {
                    empExpr.setEmpId(empId);
                });
                empExprMapper.insertBatch(exprList);
            }
    }

    /**
     * 删除员工信息
     * @param ids
     */
    @Transactional(rollbackFor = {Exception.class})
    @Override
    public void deleteByIds(List<Integer> ids) {
        // 1.删除基本信息
        empMapper.deleteByIds(ids);

        // 2.删除工作经历
        empExprMapper.deleteByEmpIds(ids);
    }

    @Override
    public Emp getById(Integer id) {
        return empMapper.getById(id);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void update(Emp emp) {
        // 1.更新基础信息
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.update(emp);

        // 2.更新经历信息
        // 2.1删除经历
        empExprMapper.deleteByEmpIds(Arrays.asList(emp.getId()));
        // 2.2添加经历
        Integer empId = emp.getId();
        List<EmpExpr> empExprs = emp.getExprList();

        if (!CollectionUtils.isEmpty(empExprs)) {
            empExprs.forEach(empExpr -> empExpr.setEmpId(empId));
            empExprMapper.insertBatch(emp.getExprList());
        }
    }

    @Override
    public List<Emp> findAll() {
        return empMapper.findAll();
    }

    @Override
    public LoginInfo login(Emp emp) {
        Emp e = empMapper.findByUsernameAndPassword(emp);
        if (e != null) {
            Map<String, Object> claims = new HashMap<>();
            claims.put("id", e.getId());
            claims.put("username", e.getUsername());
            String token = JwtUtil.generateJwt(claims);
            return new LoginInfo(e.getId(), e.getUsername(), e.getName(), token);
        }
        return null;
    }
}
