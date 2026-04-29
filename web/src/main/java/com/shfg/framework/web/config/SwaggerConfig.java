package com.shfg.framework.web.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Swagger配置类
 * 
 * @author SHFG
 * @since 2024-01-01
 */
@Configuration
public class SwaggerConfig {

    /**
     * 配置OpenAPI信息
     * 
     * @return OpenAPI
     */
    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("SHFG-Framework API")
                        .description("SHFG框架接口文档")
                        .version("1.0")
                        .contact(new Contact()
                                .name("SHFG")
                                .email("support@shfg.com")));
    }
}
