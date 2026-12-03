package com.sportsnews.config;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class AuthInterceptor implements HandlerInterceptor {
	
	//private static final Logger LOGGER = LogManager.getLogger(AuthInterceptor.class);

	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) 
	throws Exception {
		
		System.out.println("Inside pre");
		/*
		List<String> allowedIps = Arrays.asList("192.168.1.151", "192.168.1.152");
		
		String remoteAddr = request.getRemoteAddr();
		if(allowedIps.contains(remoteAddr)) {
			System.out.println("Inside if");
			return true;
		} else {	
			System.out.println("Inside else");
		return false;
		}
		*/
		
        return true;
		
	}
	
    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, 
    		org.springframework.web.servlet.ModelAndView modelAndView) throws Exception {
        System.out.println("PostHandle: Processing request completed.");
    }
    
    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        System.out.println("AfterCompletion: Request processing completed.");
    }   
}
