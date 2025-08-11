public class Main {
    public static void main(String[] args) {
        // Criando alguns livros
        Livro livro1 = new Livro("Dom Casmurro", "Machado de Assis", 1899, 45.90);
        Livro livro2 = new Livro("1984", "George Orwell", 1949, 39.90);
        Livro livro3 = new Livro("O Senhor dos Anéis", "J.R.R. Tolkien", 1954, 89.90);
        
        // Criando a biblioteca
        Biblioteca biblioteca = new Biblioteca();
        
        // Adicionando livros à biblioteca
        biblioteca.adicionarLivro(livro1);
        biblioteca.adicionarLivro(livro2);
        biblioteca.adicionarLivro(livro3);
        
        // Exibindo informações da biblioteca
        biblioteca.exibirInfoBiblioteca();
        
        // Testando empréstimo e devolução
        livro1.emprestar();
        livro2.emprestar();
        livro2.devolver();
        
        // Aplicando desconto em um livro
        livro3.aplicarDesconto(15);
        
        // Buscando livro por título
        Livro livroEncontrado = biblioteca.buscarLivroPorTitulo("1984");
        if (livroEncontrado != null) {
            System.out.println("\nLivro encontrado: " + livroEncontrado);
            System.out.println("Idade do livro em 2023: " + livroEncontrado.obterIdade(2023) + " anos");
        } else {
            System.out.println("Livro não encontrado.");
        }
        
        // Exibindo informações atualizadas
        biblioteca.exibirInfoBiblioteca();
    }
}