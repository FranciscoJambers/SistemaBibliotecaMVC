import controller.BibliotecaController;
import model.Aluno;
import model.Emprestimo;
import model.Livro;
import view.BibliotecaView;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        BibliotecaController controller = new BibliotecaController();
        BibliotecaView view = new BibliotecaView();

        Livro livro1 = new Livro(1, "Dom Casmurro", "Machado de Assis", 2);
        Livro livro2 = new Livro(2, "O Pequeno Príncipe", "Antoine de Saint-Exupéry", 1);

        Aluno aluno1 = new Aluno(1, "Ana", "3A");
        Aluno aluno2 = new Aluno(2, "Bruno", "2B");

        controller.cadastrarLivro(livro1);
        controller.cadastrarLivro(livro2);
        controller.cadastrarAluno(aluno1);
        controller.cadastrarAluno(aluno2);

        controller.registrarEmprestimo(new Emprestimo(1, livro1, aluno1, LocalDate.now()));
        controller.registrarEmprestimo(new Emprestimo(2, livro2, aluno2, LocalDate.now()));

        view.mostrarLivrosEmprestados(controller.listarLivrosEmprestadosNoMomento());
        view.mostrarAlunosComPendencia(controller.listarAlunosComEmprestimosEmAberto());

        controller.registrarDevolucao(1, LocalDate.now());
        view.mostrarEmprestimosAbertos(controller.listarEmprestimosAbertos());
    }
}
