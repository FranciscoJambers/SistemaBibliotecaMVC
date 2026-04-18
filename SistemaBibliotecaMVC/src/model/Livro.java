package model;

public class Livro {
    private int id;
    private String titulo;
    private String autor;
    private int quantidadeDisponivel;

    public Livro(int id, String titulo, String autor, int quantidadeDisponivel) {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("O título do livro não pode ser vazio.");
        }
        if (quantidadeDisponivel < 0) {
            throw new IllegalArgumentException("A quantidade do livro não pode ser negativa.");
        }
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.quantidadeDisponivel = quantidadeDisponivel;
    }

    public int getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public int getQuantidadeDisponivel() { return quantidadeDisponivel; }

    public void diminuirQuantidade() {
        if (quantidadeDisponivel <= 0) {
            throw new IllegalStateException("Não há exemplares disponíveis para empréstimo.");
        }
        quantidadeDisponivel--;
    }

    public void aumentarQuantidade() {
        quantidadeDisponivel++;
    }

    @Override
    public String toString() {
        return "Livro{id=" + id + ", titulo='" + titulo + "', autor='" + autor + "', quantidadeDisponivel=" + quantidadeDisponivel + "}";
    }
}
