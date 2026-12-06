
package br.com.takeFast;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;

@SpringBootApplication
public class TakeFastApplication {

	public static void main(String[] args) {
		SpringApplication.run(TakeFastApplication.class, args);
	}

	@Bean
	public OpenAPI apiInfo() {
		return new OpenAPI()
				.info(new Info()
						.title("Documentation Swagger")
						.version("1.0")
						.license(new License().name("Enterprise HB"))
						.description(""));
	}
}
