package br.com.rodnet.vendas;

import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class AgenteDeVendas {

	public static void main(String[] args) {
		SpringApplication.run(AgenteDeVendas.class, args);
	}

	@Bean
	public ToolCallbackProvider produtosToolCallbackProvider(VendasService service){
		return MethodToolCallbackProvider.builder()
				.toolObjects(service)
				.build();
	}

}