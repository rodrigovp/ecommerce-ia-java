package br.com.rodnet.clientes;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

import javax.validation.Valid;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ClienteService {

    private List<Cliente> clientes;

    public ClienteService(){
        this.clientes = new ArrayList<>();
        this.clientes.add(new Cliente("Tio Sam", "potus@us.com"));
        this.clientes.add(new Cliente("Pacheco", "pacheco@br.com"));
    }

    @Tool(description = "obter todos os clientes")
    public List<Cliente> obterClientes(){
        System.out.println("Obtendo todos os clientes");
        return clientes;
    }

    @Tool(description = "Buscar um cliente pelo email. Se não encontrar, retornar mensagem de erro e encerrar fluxo.")
    public ClienteResponse buscarClientePorEmail(String email) {
        System.out.println("Buscando cliente pelo email: " + email);

        return clientes.stream()
                .filter(c -> c.email().equalsIgnoreCase(email))
                .findFirst()
                .map(c -> new ClienteResponse("Cliente encontrado com sucesso", c))
                .orElse(new ClienteResponse("Cliente não encontrado com o email: " + email + ". Encerrar fluxo!", null));
    }

    @Tool(description = """
            Cadastrar um novo cliente. 
            Todos os campos são obrigatórios e devem ser informados pelo usuário, não pela LLM. 
            Se algum campo estiver faltando, o cliente não deve ser cadastrado.
            Não cadastrar clientes oriundos da criação de pedidos. Somente quando o usuário solicitar explicitamente o cadastro de um cliente.
            """)
    public ClienteResponse cadastrar(@Valid Cliente cliente){
        System.out.println("Cadastrando cliente: " + cliente.nome());
        if (clientes.stream().anyMatch(p -> p.email().equalsIgnoreCase(cliente.email()))){
            return new ClienteResponse("Cliente não será cadastrado visto que já existe cliente cadastrado com o email: " + cliente.email(), null);
        }
        this.clientes.add(cliente);
        return new ClienteResponse("cliente cadastrado com sucesso", cliente);
    }
}
