package controller;

import model.Aluno;
import model.Emprestimo;
import model.Livro;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class BibliotecaController {
    private List<Livro> livros = new ArrayList<>();
    private List<Aluno> alunos = new ArrayList<>();
    private List<Emprestimo> emprestimos = new ArrayList<>();

    public void cadastrarLivro(Livro livro) {
        livros.add(livro);
    }

    public void cadastrarAluno(Aluno aluno) {
        alunos.add(aluno);
    }

    public void registrarEmprestimo(Emprestimo emprestimo) {
        Livro livro = emprestimo.getLivro();
        if (livro.getQuantidadeDisponivel() <= 0) {
            throw new IllegalArgumentException("Não é possível emprestar o livro, pois não há quantidade disponível.");
        }
        livro.diminuirQuantidade();
        emprestimos.add(emprestimo);
    }

    public void registrarDevolucao(int idEmprestimo, LocalDate dataDevolucao) {
        Emprestimo emprestimo = buscarEmprestimoPorId(idEmprestimo);
        emprestimo.registrarDevolucao(dataDevolucao);
        emprestimo.getLivro().aumentarQuantidade();
    }

    private Emprestimo buscarEmprestimoPorId(int idEmprestimo) {
        for (Emprestimo emprestimo : emprestimos) {
            if (emprestimo.getId() == idEmprestimo) {
                return emprestimo;
            }
        }
        throw new IllegalArgumentException("Empréstimo não encontrado.");
    }

    public List<Emprestimo> listarEmprestimosAbertos() {
        List<Emprestimo> abertos = new ArrayList<>();
        for (Emprestimo emprestimo : emprestimos) {
            if (!emprestimo.isDevolvido()) {
                abertos.add(emprestimo);
            }
        }
        return abertos;
    }

    public List<Livro> listarLivrosEmprestadosNoMomento() {
        List<Livro> livrosEmprestados = new ArrayList<>();
        for (Emprestimo emprestimo : emprestimos) {
            if (!emprestimo.isDevolvido() && !livrosEmprestados.contains(emprestimo.getLivro())) {
                livrosEmprestados.add(emprestimo.getLivro());
            }
        }
        return livrosEmprestados;
    }

    public List<Aluno> listarAlunosComEmprestimosEmAberto() {
        List<Aluno> alunosComPendencia = new ArrayList<>();
        for (Emprestimo emprestimo : emprestimos) {
            if (!emprestimo.isDevolvido() && !alunosComPendencia.contains(emprestimo.getAluno())) {
                alunosComPendencia.add(emprestimo.getAluno());
            }
        }
        return alunosComPendencia;
    }
}
