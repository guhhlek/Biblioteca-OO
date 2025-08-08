public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();

        Livro livro1 = new Livro("O Hobbit", "J.R.R. Tolkien", 1937, 39.90);
        Livro livro2 = new Livro("Dom Casmurro", "Machado de Assis", 1899, 29.90);
        Livro livro3 = new Livro("1984", "George Orwell", 1949, 45.00);
        Livro livro4 = new Livro("Capitães da Areia", "Jorge Amado", 1937, 34.50);
        Livro livro5 = new Livro("A Revolução dos Bichos", "George Orwell", 1945, 32.90);
        Livro livro6 = new Livro("Grande Sertão: Veredas", "João Guimarães Rosa", 1956, 49.90);
        Livro livro7 = new Livro("O Pequeno Príncipe", "Antoine de Saint-Exupéry", 1943, 28.90);
        Livro livro8 = new Livro("Memórias Póstumas de Brás Cubas", "Machado de Assis", 1881, 31.50);
        Livro livro9 = new Livro("Cem Anos de Solidão", "Gabriel García Márquez", 1967, 54.90);
        Livro livro10 = new Livro("O Alquimista", "Paulo Coelho", 1988, 29.90);


        biblioteca.adicionarLivro(livro1);
        biblioteca.adicionarLivro(livro2);
        biblioteca.adicionarLivro(livro3);
        biblioteca.adicionarLivro(livro4);
        biblioteca.adicionarLivro(livro5);
        biblioteca.adicionarLivro(livro6);
        biblioteca.adicionarLivro(livro7);
        biblioteca.adicionarLivro(livro8);
        biblioteca.adicionarLivro(livro9);
        biblioteca.adicionarLivro(livro10);

        biblioteca.listarLivros();

        Livro procurado = biblioteca.buscarPorTitulo("O Hobbit");
        if (procurado != null) {
            procurado.emprestarLivro();
            procurado.aplicarDesconto(10);
            System.out.println("Idade do livro: " + procurado.obterIdade() + " anos");
        }

        System.out.println("\nValor total da biblioteca: R$" + biblioteca.calcularValorTotal());
    }
}
