package br.uff.sistema_academico;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@OpenAPIDefinition(
		info = @Info(
				title = "API do Sistema Acadêmico da UFF",
				version = "1.0",
				description = "API RESTful desenvolvida para o gerenciamento de alunos e turmas, construída com Spring Boot, JPA e validações."
		)
)
@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

}
