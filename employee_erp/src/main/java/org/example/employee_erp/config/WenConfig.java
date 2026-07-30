package org.example.employee_erp.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.nio.file.Paths;

@Configuration

public class WenConfig implements WebMvcConfigurer {
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        String upLoadDir = Paths.get("uploads").toAbsolutePath()
                .toUri().toString();
        registry.addResourceHandler("/images/**")
                .addResourceLocations(upLoadDir);
    }
}
