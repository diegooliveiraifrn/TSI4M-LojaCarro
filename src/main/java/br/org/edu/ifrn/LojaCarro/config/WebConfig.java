package br.org.edu.ifrn.LojaCarro.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // Expõe os arquivos da pasta local IMG/ tanto em /img/** quanto em /IMG/**
        registry.addResourceHandler("/img/**", "/IMG/**")
                .addResourceLocations("file:IMG/");
    }

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        // Libera as requisições vindas do frontend Vue 3 + Vite
        registry.addMapping("/**")
                .allowedOrigins("http://localhost:5173")
                .allowedMethods("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS")
                .allowedHeaders("*")
                .allowCredentials(true);
    }
}