/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.loguin;

import java.time.LocalDateTime;

public class Reserva {

    private int idReserva;
    private String codigoVoucher;
    private LocalDateTime dataReserva;
    private LocalDateTime dataExpiracao;
    private String statusReserva;
    private long matriculaAluno;
    private String isbnLivro;

    // Construtor vazio
    public Reserva() {}

    // Construtor sem ID e sem matrícula (mantido por compatibilidade)
    public Reserva(String codigoVoucher, LocalDateTime dataReserva, LocalDateTime dataExpiracao,
                   String statusReserva, String isbnLivro) {
        this.codigoVoucher = codigoVoucher;
        this.dataReserva = dataReserva;
        this.dataExpiracao = dataExpiracao;
        this.statusReserva = statusReserva;
        this.isbnLivro = isbnLivro;
    }

    // Construtor completo, com matrícula (utilizado pelo MeuCarrinho)
    public Reserva(String codigoVoucher, LocalDateTime dataReserva, LocalDateTime dataExpiracao,
                   String statusReserva, long matriculaAluno, String isbnLivro) {
        this.codigoVoucher = codigoVoucher;
        this.dataReserva = dataReserva;
        this.dataExpiracao = dataExpiracao;
        this.statusReserva = statusReserva;
        this.matriculaAluno = matriculaAluno;
        this.isbnLivro = isbnLivro;
    }

    // Getters e Setters
    public int getIdReserva() { return idReserva; }
    public void setIdReserva(int idReserva) { this.idReserva = idReserva; }

    public String getCodigoVoucher() { return codigoVoucher; }
    public void setCodigoVoucher(String codigoVoucher) { this.codigoVoucher = codigoVoucher; }

    public LocalDateTime getDataReserva() { return dataReserva; }
    public void setDataReserva(LocalDateTime dataReserva) { this.dataReserva = dataReserva; }

    public LocalDateTime getDataExpiracao() { return dataExpiracao; }
    public void setDataExpiracao(LocalDateTime dataExpiracao) { this.dataExpiracao = dataExpiracao; }

    public String getStatusReserva() { return statusReserva; }
    public void setStatusReserva(String statusReserva) { this.statusReserva = statusReserva; }

    public long getMatriculaAluno() { return matriculaAluno; }
    public void setMatriculaAluno(long matriculaAluno) { this.matriculaAluno = matriculaAluno; }

    public String getIsbnLivro() { return isbnLivro; }
    public void setIsbnLivro(String isbnLivro) { this.isbnLivro = isbnLivro; }
}