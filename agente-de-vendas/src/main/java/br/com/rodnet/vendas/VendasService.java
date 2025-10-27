package br.com.rodnet.vendas;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

import javax.validation.Valid;
import java.util.ArrayList;
import java.util.List;

@Service
public class VendasService {

    private List<Pedido> pedidos;

    public VendasService(){
        this.pedidos = new ArrayList<>();
    }

    @Tool(description = "obter todos os pedidos")
    public List<Pedido> obterPedidos(){
        System.out.println("Obtendo todos os pedidos");
        return pedidos;
    }

    @Tool(description = """
            Cadastrar um novo pedido. 
            Todos os campos são obrigatórios e devem ser informados pelo usuário, não pela LLM. 
            Se algum campo estiver faltando, o pedido não deve ser criado.
            """)
    public PedidoResponse cadastrar(@Valid Pedido pedido){
        System.out.println("Cadastrando pedido: " + pedido);
        this.pedidos.add(pedido);
        return new PedidoResponse("Produto cadastrado com sucesso", pedido);
    }
}
