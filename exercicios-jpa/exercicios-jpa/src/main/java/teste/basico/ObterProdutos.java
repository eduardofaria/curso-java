package teste.basico;

import infra.ProdutoDAO;
import modelo.basico.Produto;

import java.util.List;

public class ObterProdutos {
    public static void main(String[] args) {
        ProdutoDAO dao = new ProdutoDAO();
        List<Produto> produtos = dao.obterTodos();

        for (Produto produto : produtos){
            System.out.println("ID do produto: " + produto.getId() + ", Nome: " + produto.getNome());
        }

        //double precoTotal = produtos.stream().mapToDouble(Produto::getPreco).sum();

        double precoTotal = produtos.stream().map(p -> p.getPreco()).reduce(0.0, (total, preco) -> total + preco).doubleValue();

        System.out.println("Preço total: R$ " + precoTotal);
    }
}
