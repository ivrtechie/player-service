package com.sportsnews.config;

import org.apache.logging.log4j.Logger;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;

import java.util.Arrays;

import org.apache.logging.log4j.LogManager;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class ExecutionTrackerAspect {

	   private static final Logger LOGGER = LogManager.getLogger(ExecutionTrackerAspect.class);

	    // Intercepts any method annotated with @TrackExecution
	    @Around("@annotation(com.sportsnews.config.TrackExecution)")
	    public Object logExecutionDetails(ProceedingJoinPoint joinPoint) throws Throwable {
	        long startTime = System.currentTimeMillis();
	        String methodName = joinPoint.getSignature().toShortString();
	        Object[] args = joinPoint.getArgs();

	        LOGGER.info("Request to {} with arguments: {}", methodName, Arrays.toString(args));

	        // Execute the actual REST controller method
	        Object result = joinPoint.proceed();

	        long duration = System.currentTimeMillis() - startTime;
	        LOGGER.info("Response from {}, Execution time: {} ms, Returned: {}", 
	                    methodName, duration, result);

	        return result;
	    }
}
