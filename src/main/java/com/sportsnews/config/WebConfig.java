package com.sportsnews.config;

import java.io.IOException;
import java.util.List;

import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Configuration
public class WebConfig implements WebMvcConfigurer {

	AuthInterceptor authInterceptor;

	public WebConfig(AuthInterceptor authInterceptor) {
		super();
		this.authInterceptor = authInterceptor;
	}
	
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(authInterceptor)
                .addPathPatterns("/players/**");
    }
    
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/players/**")
                //.allowedOrigins("https://yourdomain.com")
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedHeaders("*")
                .allowCredentials(false);
    }
}   
    @Component
    @Order(Ordered.HIGHEST_PRECEDENCE)
    class IpWhitelistFilter extends OncePerRequestFilter {

        // Replace with your allowed client IPs
        private static final List<String> ALLOWED_IPS = List.of("192.168.1.7", "192.168.240.5");

        @Override
        protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
                throws ServletException, IOException {

            // Allow CORS preflight requests through so browser checks succeed
            if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
                filterChain.doFilter(request, response);
                return;
            }

            // Automatically resolves X-Forwarded-For because forward-headers-strategy=framework
            String clientIp = request.getRemoteAddr();

            if (!ALLOWED_IPS.contains(clientIp)) {
                response.sendError(HttpServletResponse.SC_FORBIDDEN, "Access Denied: Unauthorized IP");
                return;
            }

            filterChain.doFilter(request, response);
        }   
	
}
