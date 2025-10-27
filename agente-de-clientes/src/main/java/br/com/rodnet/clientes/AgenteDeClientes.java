package br.com.rodnet.clientes;

import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class AgenteDeClientes {

	public static void main(String[] args) {
		SpringApplication.run(AgenteDeClientes.class, args);
	}

	@Bean
	public ToolCallbackProvider produtosToolCallbackProvider(ClienteService service){
		return MethodToolCallbackProvider.builder()
				.toolObjects(service)
				.build();
	}

}