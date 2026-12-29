package com.mycompany.loguin;

public class Livro {
    private int id;
    private String titulo;
    private String autor;
    private String isbn;
    private int quantidade;
    private String editora;
    private String categoria;
    private String linkCapa;

    public Livro() {}

    public Livro(int id, String titulo, String autor, String isbn, int quantidade, String editora, String categoria, String linkCapa) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.quantidade = quantidade;
        this.editora = editora;
        this.categoria = categoria;
        this.linkCapa = linkCapa;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public int getQuantidade() { return quantidade; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }

    public String getEditora() { return editora; }
    public void setEditora(String editora) { this.editora = editora; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public String getLinkCapa() { return linkCapa; }
    public void setLinkCapa(String linkCapa) { this.linkCapa = linkCapa; }
}