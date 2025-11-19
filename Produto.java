package Exercicio_9;
public class Produto {
    
    String nome;
    double preco;
    int quantidadeEmEstoque;
    
    void vender(int quantidade) {
        if (quantidade > 0 && quantidade <= quantidadeEmEstoque) {
            quantidadeEmEstoque -= quantidade;
            System.out.println("Venda realizada.");
        } else {
            System.out.println("Quantidade inválida ou estoque insuficiente.");
        }
    }
    
    void reporEstoque(int quantidade) {
        if (quantidade > 0) {
            quantidadeEmEstoque += quantidade;
        }
    }
}
