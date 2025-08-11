

public class Biblioteca {
    private Livro[] livros;
    private int quantidadeLivros;

    public Biblioteca() {
        livros = new Livro[10]; // Capacidade para 10 livros
        quantidadeLivros = 0;
    }

    // Adiciona um livro ao array
    public void adicionarLivro(Livro livro) {
        if (quantidadeLivros < livros.length) {
            livros[quantidadeLivros] = livro;
            quantidadeLivros++;
            System.out.println("Livro \"" + livro.getTitulo() + "\" adicionado com sucesso.");
        } else {
            System.out.println("Biblioteca cheia! Não é possível adicionar mais livros.");
        }
    }

    // Busca um livro pelo título
    public Livro buscarLivroPorTitulo(String titulo) {
        for (int i = 0; i < quantidadeLivros; i++) {
            if (livros[i].getTitulo().equalsIgnoreCase(titulo)) {
                return livros[i];
            }
        }
        return null;
    }

    // Lista todos os livros disponíveis
    public void listarLivrosDisponiveis() {
        System.out.println("\nLivros disponíveis na biblioteca:");
        boolean temDisponivel = false;
        
        for (int i = 0; i < quantidadeLivros; i++) {
            if (livros[i].isDisponivel()) {
                System.out.println(livros[i].getTitulo() + " - " + livros[i].getAutor());
                temDisponivel = true;
            }
        }
        
        if (!temDisponivel) {
            System.out.println("Nenhum livro disponível no momento.");
        }
    }

    // Calcula o valor total dos livros na biblioteca
    public double calcularValorTotal() {
        double total = 0;
        for (int i = 0; i < quantidadeLivros; i++) {
            total += livros[i].getPreco();
        }
        return total;
    }

    // Método auxiliar para exibir informações da biblioteca
    public void exibirInfoBiblioteca() {
        System.out.println("\nInformações da Biblioteca:");
        System.out.println("Quantidade de livros: " + quantidadeLivros);
        System.out.println("Valor total do acervo: R$" + String.format("%.2f", calcularValorTotal()));
        listarLivrosDisponiveis();
    }
}