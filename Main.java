package Exercicio_9;
public class Main {
      public static void main(String[] args) {
        Produto produto = new Produto();
        produto.nome = "Teclado";
        produto.preco = 100.0;
        produto.quantidadeEmEstoque = 10;
        produto.vender(2);
        produto.reporEstoque(5);
        System.out.println("Estoque atual de " + produto.nome + ": " + produto.quantidadeEmEstoque);

        System.out.println("---------------------");

      }  
}
