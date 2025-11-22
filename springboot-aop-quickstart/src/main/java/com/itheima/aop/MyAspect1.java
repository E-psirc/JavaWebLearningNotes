package com.itheima.aop;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@Aspect
public class MyAspect1 {

    @Pointcut("execution(* com.itheima.service.impl.DeptServiceImpl.*(..))")
    private void pt(){}

//    @Before("execution(* com.itheima.service.impl.DeptServiceImpl.*(..))")
    @Before("pt()")
    public void before(){
        log.info("before ... ");
    }

//    @Around("execution(* com.itheima.service.impl.DeptServiceImpl.*(..))")
    @Around("pt()")
    public Object around(ProceedingJoinPoint pjp) throws Throwable {
        log.info("around before ... ");
        Object proceed = pjp.proceed();
        log.info("around after ... ");
        return proceed;
    }

//    @After("execution(* com.itheima.service.impl.DeptServiceImpl.*(..))")
    @After("pt()")
    public void after(){
        log.info("after ... ");
    }

//    @AfterReturning("execution(* com.itheima.service.impl.DeptServiceImpl.*(..))")
    @AfterReturning("pt()")
    public void afterReturning(){
        log.info("afterReturning ... ");
    }
//    @AfterThrowing("execution(* com.itheima.service.impl.DeptServiceImpl.*(..))")
    @AfterThrowing("pt()")
    public void afterThrowing(){
        log.info("afterThrowing ... ");
    }

}
