package idv.practice.WebAPI.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI orderOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("Order Management Web API")
                        .version("v1")
                        .description("提供訂單建立、支付、取消的 RESTful API")
                        .license(new License().name("Internal Use")));
    }
}
