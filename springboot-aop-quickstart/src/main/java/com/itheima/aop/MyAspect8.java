package com.itheima.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@Aspect
public class MyAspect8 {

    @Pointcut("execution(* com.itheima.service.DeptService.*(..))")
    public void pt(){}

    @Before("pt()")
    public void before(JoinPoint joinPoint){
        log.info("MyAspect8 ... before ... ");
    }

    @Around("pt()")
    public Object around(ProceedingJoinPoint joinPoint) throws Throwable {
        log.info("MyAspect8 ... around before ... ");

        //1.获取 目标对象的类名
        joinPoint.getTarget().getClass().getName();
        //2.获取 目标方法的方法名
        joinPoint.getSignature().getName();
        //3.获取 目标方法运行时传入的参数
        joinPoint.getArgs();
        //4.放行 目标方法执行
        joinPoint.proceed();
        //5.获取 目标方法的返回值
        Object result = joinPoint.proceed();

        log.info("MyAspect8 ... around after ... ");
        return result;

    }

}
