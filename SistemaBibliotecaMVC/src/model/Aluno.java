package model;

public class Aluno {
    private int id;
    private String nome;
    private String turma;

    public Aluno(int id, String nome, String turma) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do aluno não pode ser vazio.");
        }
        this.id = id;
        this.nome = nome;
        this.turma = turma;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getTurma() { return turma; }

    @Override
    public String toString() {
        return "Aluno{id=" + id + ", nome='" + nome + "', turma='" + turma + "'}";
    }
}
