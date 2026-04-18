import java.util.ArrayList;
import java.util.List;

public class ProdutoService {

    private List<Produto> produtos = new ArrayList<>();
    private int contadorId = 1;

    public void criarProduto(String nome, double preco){
        Produto p = new Produto(contadorId++, nome, preco);
        produtos.add(p);
    }

    public List<Produto> listarProdutos(){
        return produtos;
    }

    public Produto buscarPorId(int id){
        for (Produto p : produtos){
            if(p.getId() == id) return p;
        }
        return null;
    }

    public void atualizarProduto(int id, String nome, double preco){
        Produto p = buscarPorId(id);
        p.setNome(nome);
        p.setPreco(preco);
    }
    public void deletarProduto(int id){
        produtos.removeIf(p -> p.getId() == id);
    }
}


