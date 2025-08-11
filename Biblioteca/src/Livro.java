

public class Livro {
    // Atributos privados
    private String titulo;
    private String autor;
    private int anoPublicacao;
    private double preco;
    private boolean disponivel;

    // Construtor
    public Livro(String titulo, String autor, int anoPublicacao, double preco) {
        this.titulo = titulo;
        this.autor = autor;
        this.anoPublicacao = anoPublicacao;
        this.preco = preco;
        this.disponivel = true; // Por padrão, o livro está disponível quando criado
    }

    // Getters e Setters
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getAnoPublicacao() {
        return anoPublicacao;
    }

    public void setAnoPublicacao(int anoPublicacao) {
        this.anoPublicacao = anoPublicacao;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    // Métodos específicos
    public void emprestar() {
        if (disponivel) {
            disponivel = false;
            System.out.println("Livro \"" + titulo + "\" emprestado com sucesso.");
        } else {
            System.out.println("Livro \"" + titulo + "\" não está disponível para empréstimo.");
        }
    }

    public void devolver() {
        if (!disponivel) {
            disponivel = true;
            System.out.println("Livro \"" + titulo + "\" devolvido com sucesso.");
        } else {
            System.out.println("Livro \"" + titulo + "\" já está disponível.");
        }
    }

    public int obterIdade(int anoAtual) {
        if (anoAtual < anoPublicacao) {
            System.out.println("Ano atual não pode ser menor que o ano de publicação.");
            return -1;
        }
        return anoAtual - anoPublicacao;
    }

    public void aplicarDesconto(double percentual) {
        if (percentual <= 0 || percentual >= 100) {
            System.out.println("Percentual de desconto inválido.");
            return;
        }
        double desconto = preco * (percentual / 100);
        preco -= desconto;
        System.out.printf("Desconto de %.2f%% aplicado. Novo preço: R$%.2f\n", percentual, preco);
    }

    @Override
    public String toString() {
        return "Livro{" +
                "titulo='" + titulo + '\'' +
                ", autor='" + autor + '\'' +
                ", anoPublicacao=" + anoPublicacao +
                ", preco=" + preco +
                ", disponivel=" + disponivel +
                '}';
    }
}