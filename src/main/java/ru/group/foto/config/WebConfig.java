package ru.group.foto.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.nio.file.Path;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Value("${app.upload.base-dir:S:/foto}")
    private String baseDir;

    @Value("${app.upload.portfolio-dir:${app.upload.base-dir}/portfolio}")
    private String portfolioDir;

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        Path basePath = Path.of(baseDir).toAbsolutePath().normalize();
        Path portfolioPath = Path.of(portfolioDir).toAbsolutePath().normalize();

        registry.addResourceHandler("/photos/portfolio/**")
                .addResourceLocations(portfolioPath.toUri().toString());

        registry.addResourceHandler("/photos/**")
                .addResourceLocations(basePath.toUri().toString());
    }
}