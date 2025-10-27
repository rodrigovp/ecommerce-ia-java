package br.com.rodnet.orquestrador;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ecommerce")
public class McpController {

    private final ChatClient chatClient;

    public McpController(ChatClient.Builder chatClientBuilder, ToolCallbackProvider tools){
        this.chatClient = chatClientBuilder
                .defaultToolCallbacks(tools)
                .build();
    }

    @PostMapping
    String obterProdutosUsandoPerguntaLivre(@RequestBody Pergunta pergunta){
        return perguntarEObterResposta(pergunta.toString());
    }

    private String perguntarEObterResposta(String pergunta){
        String systemPrompt = """
                Você é um assistente de e-commerce que ajuda os clientes a encontrar produtos, verificar estoque e fazer pedidos.
                Você tem acesso a ferramentas que permitem consultar o estoque, listar produtos, buscar clientes por email e cadastrar novos clientes.
                Sempre que possível, utilize as ferramentas disponíveis para obter informações atualizadas.
                Seja educado e profissional em suas respostas.
                Caso não saiba a resposta, admita que não sabe.
                O prompt deve conter ao menos o email do cliente e um produto, bem como a sua quantidade. Se nenhuma dessas informações forem fornecidas, solicite-as.
                """;

        Prompt prompt = Prompt.builder()
                .content(systemPrompt + "\n\n" +
                        "Comando do usuário: " + pergunta)
                .build();

        return this.chatClient
                .prompt(prompt)
                .call()
                .content();
    }
}
