package com.gzhu.aop;

import com.gzhu.mapper.OperateLogMapper;
import com.gzhu.pojo.OperateLog;
import com.gzhu.utils.ThreadLocal;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.validation.ObjectError;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;

@Slf4j
@Aspect
@Component
public class OperationLogAop {

    @Autowired
    private OperateLogMapper operateLogMapper;

    @Around("@annotation(com.gzhu.anno.Log)")
    public Object operationLog(ProceedingJoinPoint pjp) throws Throwable {
        long begin = System.currentTimeMillis();

        Object result = pjp.proceed();

        long end = System.currentTimeMillis();

        String className = pjp.getTarget().getClass().getName();
        String methodName = pjp.getSignature().getName();
        String methodParams = Arrays.toString(pjp.getArgs());
        String returnValue = (result != null ? result.toString() : "void");

        OperateLog oLog = new OperateLog();
        oLog.setOperateEmpId(ThreadLocal.getCurrentId());
        oLog.setOperateTime(LocalDateTime.now());
        oLog.setClassName(className);
        oLog.setMethodName(methodName);
        oLog.setMethodParams(methodParams);
        oLog.setReturnValue(returnValue);
        oLog.setCostTime(end-begin);

        operateLogMapper.insert(oLog);

        return result;

    }
}
