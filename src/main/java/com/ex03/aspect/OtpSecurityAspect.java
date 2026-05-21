package com.ex03.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class OtpSecurityAspect {
    @Around("@annotation(com.ex03.annotation.RequiresOTP)")
    public Object checkOtp(ProceedingJoinPoint joinPoint) throws Throwable {
        Object[] args = joinPoint.getArgs();
        String otp = null;
        for (Object arg : args) {
            if (arg instanceof String && ((String) arg).matches("\\d{6}"))
                otp = (String) arg;
        }
        if (otp == null || otp.trim().isEmpty()) {
            throw new RuntimeException("OTP is required for this operation");
        }
        if(!verifyOtp(otp)){
            throw new RuntimeException("Invalid OTP");
        }
        return joinPoint.proceed();
    }
    private boolean verifyOtp(String otp) {
        return "123456".equals(otp);
    }
}
