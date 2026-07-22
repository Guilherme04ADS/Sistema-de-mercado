import java.util.ArrayList;

public class Carrinho {
    private ArrayList<Produto> produtos = new ArrayList<>();

    public void adicionarProduto(Produto produto) {
        produtos.add(produto);
    }

    public boolean removerProduto(Produto produto) {
        return produtos.remove(produto);
    }

    public void mostrarCarrinho() {
        if (produtos.isEmpty()) {
            System.out.println("Carrinho vazio.");
            return;
        }
        System.out.println("===== CARRINHO =====");
        for (Produto p : produtos) {
            System.out.println(p.getNome());
        }
        System.out.printf("Total: R$%.2f%n", calcularTotal());
    }

    public double calcularTotal() {
        double total = 0;
        for (Produto p : produtos) {
            total += p.getPreco();
        }
        return total;
    }

    public ArrayList<Produto> getProdutos() {
        return produtos;
    }

    public void limparCarrinho() {
        produtos.clear();
    }

    public void gerarCupom() {
        if (produtos.isEmpty()) {
            System.out.println("Carrinho vazio.");
            return;
        }
        System.out.println("========= CUPOM =========");
        for (Produto p : produtos) {
            String linha = p.getNome();
            String preco = String.format("R$%.2f", p.getPreco());
            int pontosNecessarios = 25 - linha.length() - preco.length();
            StringBuilder pontos = new StringBuilder();
            for (int i = 0; i < pontosNecessarios; i++) {
                pontos.append(".");
            }
            System.out.println(linha + pontos + preco);
        }
        System.out.println("-------------------------");
        System.out.printf("TOTAL........R$%.2f%n", calcularTotal());
    }
}