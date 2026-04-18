package view;

import model.Aluno;
import model.Emprestimo;
import model.Livro;

import java.util.List;

public class BibliotecaView {
    public void mostrarMensagem(String mensagem) {
        System.out.println(mensagem);
    }

    public void mostrarLivrosEmprestados(List<Livro> livros) {
        System.out.println("=== LIVROS EMPRESTADOS NO MOMENTO ===");
        for (Livro livro : livros) {
            System.out.println(livro);
        }
    }

    public void mostrarAlunosComPendencia(List<Aluno> alunos) {
        System.out.println("\n=== ALUNOS COM LIVROS EM ABERTO ===");
        for (Aluno aluno : alunos) {
            System.out.println(aluno);
        }
    }

    public void mostrarEmprestimosAbertos(List<Emprestimo> emprestimos) {
        System.out.println("\n=== EMPRÉSTIMOS EM ABERTO ===");
        for (Emprestimo emprestimo : emprestimos) {
            System.out.println(emprestimo);
        }
    }
}
