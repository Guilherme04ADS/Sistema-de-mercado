import java.util.ArrayList;
import java.util.Scanner;

public class SistemaMercado {
    private ArrayList<Produto> produtos = new ArrayList<>();
    private Carrinho carrinho = new Carrinho();
    private Scanner scanner = new Scanner(System.in);
    private int opcao;

    public void iniciar() {
        do {
            System.out.println("\n========= MERCADO =========");
            System.out.println("1 - Cadastrar produto");
            System.out.println("2 - Listar produtos");
            System.out.println("3 - Adicionar ao carrinho");
            System.out.println("4 - Remover do carrinho");
            System.out.println("5 - Mostrar carrinho");
            System.out.println("6 - Finalizar compra");
            System.out.println("0 - Sair");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    cadastrarProduto();
                    break;
                case 2:
                    listarProdutos();
                    break;
                case 3:
                    adicionarAoCarrinho();
                    break;
                case 4:
                    removerDoCarrinho();
                    break;
                case 5:
                    carrinho.mostrarCarrinho();
                    break;
                case 6:
                    finalizarCompra();
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção não encontrada.");
            }
        } while (opcao != 0);

        scanner.close();
    }

    private void cadastrarProduto() {
        System.out.println("Digite o ID do produto:");
        int id = scanner.nextInt();
        scanner.nextLine();

        if (buscarProdutoPorId(id) != null) {
            System.out.println("Já existe um produto com esse ID.");
            return;
        }

        System.out.println("Digite o nome do produto:");
        String nome = scanner.nextLine();

        System.out.println("Digite o preço do produto:");
        double preco = scanner.nextDouble();

        if (preco < 0) {
            System.out.println("Preço não pode ser negativo.");
            return;
        }

        System.out.println("Digite a quantidade em estoque:");
        int estoque = scanner.nextInt();
        scanner.nextLine();

        if (estoque < 0) {
            System.out.println("Estoque não pode ser negativo.");
            return;
        }

        Produto novoProduto = new Produto(id, nome, preco, estoque);
        produtos.add(novoProduto);
        System.out.println("Produto cadastrado com sucesso!");
    }

    private void listarProdutos() {
        if (produtos.isEmpty()) {
            System.out.println("Não há produtos cadastrados.");
            return;
        }
        System.out.println("Produtos cadastrados:");
        for (Produto p : produtos) {
            System.out.println("ID: " + p.getId());
            System.out.println("Nome: " + p.getNome());
            System.out.printf("Preço: R$%.2f%n", p.getPreco());
            System.out.println("Estoque: " + p.getEstoque());
            System.out.println("---");
        }
    }

    private Produto buscarProdutoPorId(int id) {
        for (Produto p : produtos) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    private void adicionarAoCarrinho() {
        System.out.println("Digite o ID do produto:");
        int id = scanner.nextInt();
        scanner.nextLine();

        Produto produto = buscarProdutoPorId(id);
        if (produto == null) {
            System.out.println("Produto não encontrado.");
            return;
        }

        if (produto.getEstoque() == 0) {
            System.out.println("Produto sem estoque.");
            return;
        }

        System.out.println("Quantidade desejada:");
        int quantidade = scanner.nextInt();
        scanner.nextLine();

        if (quantidade <= 0) {
            System.out.println("Quantidade inválida.");
            return;
        }

        if (quantidade > produto.getEstoque()) {
            System.out.println("Estoque insuficiente.");
            return;
        }

        for (int i = 0; i < quantidade; i++) {
            carrinho.adicionarProduto(produto);
        }
        produto.diminuirEstoque(quantidade);
        System.out.println("Produto adicionado ao carrinho.");
    }

    private void removerDoCarrinho() {
        System.out.println("Digite o ID do produto:");
        int id = scanner.nextInt();
        scanner.nextLine();

        Produto produto = buscarProdutoPorId(id);
        if (produto == null) {
            System.out.println("Produto não encontrado.");
            return;
        }

        boolean removeu = carrinho.removerProduto(produto);
        if (removeu) {
            produto.aumentarEstoque(1);
            System.out.println("Produto removido do carrinho.");
        } else {
            System.out.println("Esse produto não está no carrinho.");
        }
    }

    private void finalizarCompra() {
        carrinho.gerarCupom();
        System.out.println("\nCompra finalizada.");
        System.out.printf("Valor total: R$%.2f%n", carrinho.calcularTotal());
        carrinho.limparCarrinho();
    }
}