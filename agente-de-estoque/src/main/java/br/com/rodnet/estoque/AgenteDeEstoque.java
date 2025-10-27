package br.com.rodnet.estoque;

import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Lazy;

@SpringBootApplication
public class AgenteDeEstoque {

	public static void main(String[] args) {
		SpringApplication.run(AgenteDeEstoque.class, args);
	}

    @Bean
    public ToolCallbackProvider estoqueToolCallbackProvider(EstoqueService service){
        return MethodToolCallbackProvider.builder()
                .toolObjects(service)
                .build();
    }

    @Bean
    public ToolCallbackProvider agenteToolCallbackProvider(EstoqueService service,
                                                           @Lazy AgenteEstoqueService agenteEstoqueService){
        return MethodToolCallbackProvider.builder()
                .toolObjects(service, agenteEstoqueService)
                .build();
    }
}