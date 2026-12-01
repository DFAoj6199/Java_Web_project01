package com.gzhu.service.Impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.gzhu.mapper.EmpExprMapper;
import com.gzhu.mapper.EmpMapper;
import com.gzhu.pojo.*;
import com.gzhu.service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class EmpServiceImpl implements EmpService {

    @Autowired
    private EmpMapper empMapper;

    @Autowired
    private EmpExprMapper empExprMapper;

    @Autowired
    private EmpLogServiceImpl empLogService;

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
        try {
            // 1.保存基础信息
            emp.setCreateTime(LocalDateTime.now());
            emp.setUpdateTime(LocalDateTime.now());
            empMapper.insert(emp);

            Integer empId = emp.getId();

            int i = 1/0;

            // 2.保存工作经历
            List<EmpExpr> exprList = emp.getExprList();

            if (!CollectionUtils.isEmpty(exprList)) {
                exprList.forEach(empExpr -> {
                    empExpr.setEmpId(empId);
                });
                empExprMapper.insertBatch(exprList);
            }
        } finally {
            EmpLog empLog = new EmpLog(null, LocalDateTime.now(), "添加员工:" + emp);
            empLogService.insertLog(empLog);
        }
    }
}
