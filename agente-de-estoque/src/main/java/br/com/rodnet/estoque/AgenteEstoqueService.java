package br.com.rodnet.estoque;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

@Service
class AgenteEstoqueService {

    private final ChatClient chatClient;

    AgenteEstoqueService(ChatClient.Builder chatClientBuilder, ToolCallbackProvider estoqueToolCallbackProvider){
        this.chatClient = chatClientBuilder.defaultToolCallbacks(estoqueToolCallbackProvider).build();
    }

    @Tool(description = """
            Agente de estoque que usa LLM e pode chamar ferramentas internas para obter respostas
            """)
    String consultarEstoqueUsandoLLM(String pergunta){
        System.out.println("Usando o agente de estoque para lidar com produtos");

        String prompt = """
                Use SEMPRE este método quando o orquestrador enviar perguntas abertas sobre produtos.
                """;

        return chatClient.prompt()
                .system(prompt)
                .user(pergunta)
                .call()
                .content();
    }
}
