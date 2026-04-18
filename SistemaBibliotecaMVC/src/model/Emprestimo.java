package model;

import java.time.LocalDate;

public class Emprestimo {
    private int id;
    private Livro livro;
    private Aluno aluno;
    private LocalDate dataEmprestimo;
    private boolean devolvido;
    private LocalDate dataDevolucao;

    public Emprestimo(int id, Livro livro, Aluno aluno, LocalDate dataEmprestimo) {
        this.id = id;
        this.livro = livro;
        this.aluno = aluno;
        this.dataEmprestimo = dataEmprestimo;
        this.devolvido = false;
    }

    public int getId() { return id; }
    public Livro getLivro() { return livro; }
    public Aluno getAluno() { return aluno; }
    public LocalDate getDataEmprestimo() { return dataEmprestimo; }
    public boolean isDevolvido() { return devolvido; }
    public LocalDate getDataDevolucao() { return dataDevolucao; }

    public void registrarDevolucao(LocalDate dataDevolucao) {
        if (devolvido) {
            throw new IllegalStateException("Este empréstimo já foi devolvido.");
        }
        this.devolvido = true;
        this.dataDevolucao = dataDevolucao;
    }

    @Override
    public String toString() {
        return "Emprestimo{id=" + id +
                ", livro='" + livro.getTitulo() + '\'' +
                ", aluno='" + aluno.getNome() + '\'' +
                ", dataEmprestimo=" + dataEmprestimo +
                ", devolvido=" + devolvido +
                (dataDevolucao != null ? ", dataDevolucao=" + dataDevolucao : "") +
                "}";
    }
}
