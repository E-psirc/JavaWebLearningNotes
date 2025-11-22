package com.example.tliaswebmanagement.aop;

import com.alibaba.fastjson.JSONObject;
import com.example.tliaswebmanagement.mapper.OperateLogMapper;
import com.example.tliaswebmanagement.pojo.OperateLog;
import com.example.tliaswebmanagement.utils.JwtUtils;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.lang.reflect.Array;
import java.time.LocalDateTime;
import java.util.Arrays;

@Component
@Slf4j
@Aspect
public class LogAspect {

    @Autowired
    HttpServletRequest request;

    @Autowired
    OperateLogMapper operateLogMapper;

    @Around("@annotation(com.example.tliaswebmanagement.anno.Log)")
    public Object recordLog(ProceedingJoinPoint joinPoint) throws Throwable {

        //用户名
        String jwt = request.getHeader("token");
        Claims claims = JwtUtils.parseJWT(jwt);
        Integer operateUser = (Integer) claims.get("id");

        //操作时间
        LocalDateTime operateTime = LocalDateTime.now();

        //操作类名
        String operateClass = joinPoint.getTarget().getClass().getName();

        //操作方法
        String operateMethod = joinPoint.getSignature().getName();

        //方法参数
        Object[] args = joinPoint.getArgs();
        String methodParams = Arrays.toString(args);

        //运行时间
        long begin = System.currentTimeMillis();
        Object result = joinPoint.proceed();
        long end = System.currentTimeMillis();
        long costTime = end - begin;

        //返回值
        String returnValue = JSONObject.toJSONString(result);

        //记录操作日志
        OperateLog operateLog = new OperateLog(null,operateUser,operateTime,operateClass,operateMethod,methodParams,returnValue,costTime);
        operateLogMapper.insert(operateLog);

        log.info("AOP 记录操作日志：{}",operateLog);

        return result;

    }

}
