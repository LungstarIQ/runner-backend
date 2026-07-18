package com.runner.backend.config;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class FilterConfig {

    // Was FirebaseTokenFilter -- swapped to DevUserFilter while auth is
    // deferred (see DevUserFilter's comment for how to swap back).
    private final DevUserFilter devUserFilter;

    @Bean
    public FilterRegistrationBean<DevUserFilter> devUserFilterRegistration() {
        FilterRegistrationBean<DevUserFilter> registration = new FilterRegistrationBean<>();
        registration.setFilter(devUserFilter);
        registration.addUrlPatterns("/api/*");
        return registration;
    }
}
