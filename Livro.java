    public class Livro {
    private String titulo;
    private String autor;
    private int anoPublicado;
    private double preco;
    private boolean disponivel;

    public Livro(String titulo, String autor, int anoPublicado, double preco) {
        this.titulo = titulo;
        this.autor = autor;
        this.anoPublicado = anoPublicado;
        this.preco = preco;
        this.disponivel = true; // Por padrão, está disponível
    }

    public void emprestarLivro() {
        if (disponivel) {
            disponivel = false;
            System.out.println("Livro emprestado com sucesso.");
        } else {
            System.out.println("Livro não está disponível.");
        }
    }

    public void devolverLivro() {
        disponivel = true;
        System.out.println("Livro devolvido com sucesso.");
    }

    public int obterIdade() {
        return java.time.Year.now().getValue() - anoPublicado;
    }

    public void aplicarDesconto(double percentual) {
        if (percentual > 0 && percentual <= 100) {
            preco -= preco * (percentual / 100);
        }
    }

    // Getters e Setters

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }

    public int getAnoPublicado() { return anoPublicado; }
    public void setAnoPublicado(int anoPublicado) { this.anoPublicado = anoPublicado; }

    public double getPreco() { return preco; }
    public void setPreco(double preco) { this.preco = preco; }

    public boolean isDisponivel() { return disponivel; }
    public void setDisponivel(boolean disponivel) { this.disponivel = disponivel; }

    @Override
    public String toString() {
        return titulo + " - " + autor + " (" + anoPublicado + ") - R$" + preco + " - " +
                (disponivel ? "Disponível" : "Emprestado");
    }
}
