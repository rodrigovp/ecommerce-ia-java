package br.com.rodnet.estoque;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

import javax.validation.Valid;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class EstoqueService {

    private List<Produto> produtos;

    public EstoqueService(){
        this.produtos = new ArrayList<>();
        this.produtos.add(new Produto("Palmeiras", "Manual de como não ter mundial", "Um guia completo de como vencer diversos campeonatos....menos o mais importante", new BigDecimal("4000.00"), "mitos"));
        this.produtos.add(new Produto("Corinthians", "Pacote Fiel: Sofrimento, Milagre e Glória", "Inclui o drama de 2007, o milagre de 2012 e a certeza de que a Fiel nunca abandona. Ideal para quem entende que ser Corinthians é viver intensamente.", new BigDecimal("1000000.00"), "orgulho"));
        this.produtos.add(new Produto("São Paulo", "Plano de Sócio Torcedor Fantasma", " Ideal para quem só aparece na final. Inclui ingresso virtual e desculpa pronta para sumir na fase ruim.", BigDecimal.ZERO, "Torcida"));
        this.produtos.add(new Produto("Santos", "Museu do Pelé portátil", "Porque depois do Rei, ficou difícil lembrar de mais alguém.", new BigDecimal("10.58"), "viúvas"));
    }

    @Tool(description = "Apenas o agente deve utilizar essa tool. Não a use diretamente em perguntas abertas.")
    public List<Produto> obterProdutos(){
        System.out.println("Obtendo todos os produtos");
        return produtos;
    }

    @Tool(description = """
            Cadastrar um novo produto. 
            Todos os campos são obrigatórios e devem ser informados pelo usuário, não pela LLM. 
            Se algum campo estiver faltando, o produto não deve ser cadastrado.
            """)
    public ProdutoResponse cadastrar(@Valid Produto produto){
        System.out.println("Cadastrando produto: " + produto.nome());
        if (produtos.stream().anyMatch(p -> p.time().equalsIgnoreCase(produto.time()))){
            return new ProdutoResponse("Produto não será cadastrado visto que já existe produto cadastrado para o time: " + produto.time(), null);
        }
        this.produtos.add(produto);
        return new ProdutoResponse("Produto cadastrado com sucesso", produto);
    }
}
