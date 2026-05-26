package br.com.controlerlivros;

import java.util.ArrayList;

public class Biblioteca {

    private ArrayList<Livro> livros = new ArrayList<>();

    public Biblioteca() {}

    public void adicionarLivro(Livro livro) {
        livros.add(livro);
    }

    public void listarLivros() {
        if (this.livros.isEmpty()) {
            System.out.println("O array está vazio! Nenhum livro cadastrado.");
        } else {
            for (Livro l : livros) {
                System.out.println("Titulo: " + l.titulo);
                System.out.println("Autor: " + l.autor + "\n");
            }
        }
    }
}