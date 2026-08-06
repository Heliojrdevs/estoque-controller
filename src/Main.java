
import dao.ClienteDao;
import dao.ProdutoDao;
import model.Cliente;
import model.Produto;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ProdutoDao produtoDao = new ProdutoDao();
        ClienteDao clienteDao = new ClienteDao();
        Scanner sc = new Scanner(System.in);
        int opcaoPrincipal;

        do {
            System.out.println("=== MENU PRINCIPAL ===");
            System.out.println("1 - Gerenciar Produtos");
            System.out.println("2 - Gerenciar Clientes");
            System.out.println("0 - Sair");
            opcaoPrincipal = sc.nextInt();
            sc.nextLine();

            switch (opcaoPrincipal) {
                case 1:

                    int opcaoProduto;
                    do {
                        System.out.println("\n=== MENU PRODUTOS ===");
                        System.out.println("1 - Listar produtos");
                        System.out.println("2 - Cadastrar produto");
                        System.out.println("3 - Buscar produto por ID");
                        System.out.println("4 - Atualizar produto");
                        System.out.println("5 - Deletar produto");
                        System.out.println("0 - Sair");
                        System.out.print("Escolha uma opção: ");
                        opcaoProduto = sc.nextInt();
                        sc.nextLine();

                        switch (opcaoProduto) {

                            case 1:
                                try {
                                    for (Produto produto : produtoDao.listarTodos()) {
                                        System.out.println(produto);
                                    }
                                } catch (SQLException e) {
                                    throw new RuntimeException(e);

                                }
                                break;

                            case 2:
                                System.out.print("Nome: ");
                                String nome = sc.nextLine();

                                System.out.print("Descrição: ");
                                String descricao = sc.nextLine();

                                System.out.print("Preço: ");
                                BigDecimal preco = new BigDecimal(sc.nextLine());

                                System.out.print("Quantidade em estoque: ");
                                int quantidade = Integer.parseInt(sc.nextLine());

                                Produto produto = new Produto(nome, descricao, preco, quantidade);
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

                                Produto produto1 = new Produto(nomeUpdate, descricaoUpdate, precoUpdate, quantidadeUpdate);
                                produto1.setId(id);
                                try {
                                    if (produtoDao.atualizarProduto(produto1)) {
                                        System.out.println("Produto Atualizado.");
                                    } else {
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
                                    if (produtoDao.deletarProduto(idDeletar)) {
                                        System.out.println("Produto deletado.");
                                    } else {
                                        System.out.println("Poduto não deletado.");
                                    }
                                } catch (SQLException e) {
                                    throw new RuntimeException(e);
                                }
                                break;
                        }
                    } while (opcaoProduto != 0);

                    break;
                case 2:
                    int opcaoCliente;
                    do {
                        System.out.println("\n=== MENU CLIENTES ===");
                        System.out.println("1 - Listar clientes");
                        System.out.println("2 - Cadastrar cliente");
                        System.out.println("3 - Buscar cliente por ID");
                        System.out.println("4 - Atualizar cliente");
                        System.out.println("5 - Deletar cliente");
                        System.out.println("0 - Sair");
                        System.out.print("Escolha uma opção: ");
                        opcaoCliente = sc.nextInt();
                        sc.nextLine();

                        switch (opcaoCliente) {

                            case 1:
                                try {
                                    for (Cliente cliente : clienteDao.listarTodos()) {
                                        System.out.println(cliente);
                                    }
                                } catch (SQLException e) {
                                    throw new RuntimeException(e);

                                }
                                break;

                            case 2:
                                System.out.print("Nome: ");
                                String nome = sc.nextLine();

                                System.out.print("Cpf: ");
                                String cpf = sc.nextLine();

                                System.out.print("email: ");
                                String email = sc.nextLine();

                                System.out.print("telefone: ");
                                String telefone = sc.nextLine();

                                Cliente cliente = new Cliente(nome, cpf, email, telefone);
                                try {
                                    clienteDao.salvarCliente(cliente);
                                } catch (SQLException e) {
                                    throw new RuntimeException(e);
                                }
                                System.out.println("Cliente Cadastrado com sucesso!");
                                break;

                            case 3:
                                System.out.print("Digite o ID do cliente: ");
                                int idBusca = sc.nextInt();
                                sc.nextLine();
                                try {
                                    System.out.println(clienteDao.buscarPorId(idBusca));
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

                                System.out.print("Cpf: ");
                                String cpfupdate = sc.nextLine();

                                System.out.print("Email: ");
                                String emailUpdate = sc.nextLine();

                                System.out.print("telefone: ");
                                String telefoneUpdate= sc.nextLine();

                                Cliente cliente1 = new Cliente(nomeUpdate, cpfupdate, emailUpdate, telefoneUpdate);
                                cliente1.setId(id);
                                try {
                                    if (clienteDao.atualizarCliente(cliente1)) {
                                        System.out.println("Cliente Atualizado.");
                                    } else {
                                        System.out.println("Cliente não encontrado.");
                                    }
                                } catch (SQLException e) {
                                    throw new RuntimeException(e);
                                }
                                break;

                            case 5:
                                System.out.print("Digite o ID do cliente: ");
                                int idDeletar = sc.nextInt();
                                sc.nextLine();

                                try {
                                    if (clienteDao.deletarCliente(idDeletar)) {
                                        System.out.println("Cliente deletado.");
                                    } else {
                                        System.out.println("Cliente não deletado.");
                                    }
                                } catch (SQLException e) {
                                    throw new RuntimeException(e);
                                }
                                break;
                        }
                    } while (opcaoCliente != 0);
                    break;
            }
        } while (opcaoPrincipal != 0);
    }
}
