package com.mycompany.loguin;

public class Emprestimo {

    private int id;
    private long idAluno;
    private int idLivro;
    private String matriculaAluno;
    private String dataEmprestimo;
    private String dataDevolucao;
    private String status;

    // Construtor vazio
    public Emprestimo() {}

    // Construtor de 2 parâmetros
    public Emprestimo(long idAluno, int idLivro) {
        this.idAluno = idAluno;
        this.idLivro = idLivro;
    }

    // Construtor de 4 parâmetros (utilizado pelo BalcaoRetirada)
    public Emprestimo(long idAluno, int idLivro, String dataEmprestimo, String dataDevolucao) {
        this.idAluno = idAluno;
        this.idLivro = idLivro;
        this.matriculaAluno = String.valueOf(idAluno);
        this.dataEmprestimo = dataEmprestimo;
        this.dataDevolucao = dataDevolucao;
        this.status = "ativo";
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public long getIdAluno() { return idAluno; }
    public void setIdAluno(long idAluno) { this.idAluno = idAluno; }

    public int getIdLivro() { return idLivro; }
    public void setIdLivro(int idLivro) { this.idLivro = idLivro; }

    public String getMatriculaAluno() { return matriculaAluno; }
    public void setMatriculaAluno(String matriculaAluno) { this.matriculaAluno = matriculaAluno; }

    public String getDataEmprestimo() { return dataEmprestimo; }
    public void setDataEmprestimo(String dataEmprestimo) { this.dataEmprestimo = dataEmprestimo; }

    public String getDataDevolucao() { return dataDevolucao; }
    public void setDataDevolucao(String dataDevolucao) { this.dataDevolucao = dataDevolucao; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}