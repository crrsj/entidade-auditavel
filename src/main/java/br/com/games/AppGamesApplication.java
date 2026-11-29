package br.com.games;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
@OpenAPIDefinition(
		info = @Info(
				title = "Entidade Auditável",
				version = "1.0",
				description = "Registra automaticamente datas de criação e atualização nas entidades",
				contact = @Contact(name = "Carlos Roberto", email = "crrsj1@gmail.com")
		)
)

public class AppGamesApplication {

	public static void main(String[] args) {
		SpringApplication.run(AppGamesApplication.class, args);
	}

}
