import java.util.Scanner;

public class Main {
    public static void main (String[] args){
        ProdutoService service = new ProdutoService();

        Scanner sc = new Scanner(System.in);

        int opcao;

        do {
            System.out.println("\n----- CAFETERIA-----");
            System.out.println("1 - CRIAR PRODUTO");
            System.out.println("2 - LISTAR PRODUTO");
            System.out.println("3 - ATUALIZAR PRODUTO");
            System.out.println("4 - DELETAR PRODUTO");
            System.out.println("0 - SAIR");
            opcao  = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Nome: ");

                    String nome = sc.nextLine();
                    System.out.println("Preço:");
                    double preco = sc.nextDouble();
                    service.criarProduto(nome, preco);
                    break;
                
                case 2: 
                    for(Produto p : service.listarProdutos()){
                        System.out.println(p);
                    }
                    break;
                case 3: 
                    System.out.println("ID: ");
                    int idUpdate = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Novo nome: ");
                    String novoNome = sc.nextLine();

                    System.out.println("Novo Preco");
                    double novoPreco = sc.nextDouble();

                    service.atualizarProduto(idUpdate, novoNome, novoPreco);
                break;

                case 4: 
                    System.out.println("ID: ");

                    int idDelete = sc.nextInt();
                    
                    service.deletarProduto(idDelete);
                break;
            } 
        } while(opcao != 0);

        sc.close();
    }
}