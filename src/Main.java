
import dao.ProdutoDao;
import model.Produto;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ProdutoDao produtoDao = new ProdutoDao();
        Scanner sc = new Scanner(System.in);
        int opcao;
        do {
            System.out.println("\n=== MENU PRODUTOS ===");
            System.out.println("1 - Listar produtos");
            System.out.println("2 - Cadastrar produto");
            System.out.println("3 - Buscar produto por ID");
            System.out.println("4 - Atualizar produto");
            System.out.println("5 - Deletar produto");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao){

                case 1:
                    try {
                        for (Produto produto : produtoDao.listarTodos()) {
                            System.out.println(produto);
                        }
                    } catch (SQLException e) {
                        throw new RuntimeException(e);

                    }break;

                case 2:
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();

                    System.out.print("Descrição: ");
                    String descricao = sc.nextLine();

                    System.out.print("Preço: ");
                    BigDecimal preco = new BigDecimal(sc.nextLine());

                    System.out.print("Quantidade em estoque: ");
                    int quantidade = Integer.parseInt(sc.nextLine());

                    Produto produto = new Produto(nome,descricao,preco,quantidade);
                    try {
                        produtoDao.salvarProduto(produto);
                    } catch (SQLException e) {
                        throw new RuntimeException(e);
                    }
                    System.out.println("Produto Cadastrado com sucesso!");
                    break;

                case 3:
                    System.out.print("Digite o ID do produto: ");
                    int idBusca = sc.nextInt();
                    sc.nextLine();
                    try {
                        System.out.println(produtoDao.buscarPorId(idBusca));
                    } catch (SQLException e) {
                        throw new RuntimeException(e);
                    }
                    break;
                case 4:

                    System.out.print("id: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Nome: ");
                    String nomeUpdate = sc.nextLine();

                    System.out.print("Descrição: ");
                    String descricaoUpdate = sc.nextLine();

                    System.out.print("Preço: ");
                    BigDecimal precoUpdate = new BigDecimal(sc.nextLine());

                    System.out.print("Quantidade em estoque: ");
                    int quantidadeUpdate = Integer.parseInt(sc.nextLine());

                    Produto produto1 = new Produto(nomeUpdate,descricaoUpdate,precoUpdate,quantidadeUpdate);
                    produto1.setId(id);
                    try {
                        if (produtoDao.atualizarProduto(produto1)){
                            System.out.println("Produto Atualizado.");
                        }else{
                            System.out.println("Produto não encontrado.");
                        }
                    } catch (SQLException e) {
                        throw new RuntimeException(e);
                    }
                    break;

                case 5:
                    System.out.print("Digite o ID do produto: ");
                    int idDeletar = sc.nextInt();
                    sc.nextLine();

                    try {
                        if(produtoDao.deletarProduto(idDeletar)) {
                            System.out.println("Produto deletado.");
                        }else{
                            System.out.println("Poduto não deletado.");
                        }
                    } catch (SQLException e) {
                        throw new RuntimeException(e);
                    }
                    break;
            }
        } while (opcao != 0);
    }
}


