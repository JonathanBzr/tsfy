/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.edu.ifpar.tsi3.tsfy.dominio;

/**
 *
 * @author 1071759
 */
public class Playlist {
    
    private Usuario dono;
    
    private String nome;
    
    private String descricao;
    
    private Musica[] musicas;
    private int tamanho = 0;
    private static final int CAPACIDADE_INICIAL = 10;
    
    public Playlist() {
        this.musicas = new Musica[CAPACIDADE_INICIAL];
    }

    public Playlist(Usuario dono, String nome, String descricao) {
        this.dono = dono;
        this.nome = nome;
        this.descricao = descricao;
        this.musicas = new Musica[CAPACIDADE_INICIAL];
    }

    public Usuario getDono() {
        return dono;
    }

    public void setDono(Usuario dono) {
        this.dono = dono;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public java.util.ArrayList<Musica> getMusicas() {
        // Retornar cópia com o tamanho correto
        Musica[] copia = new Musica[this.tamanho];
        for (int i = 0; i < this.tamanho; i++) {
            copia[i] = this.musicas[i];
        }
        // Nota: alteramos o tipo de retorno para ArrayList por compatibilidade anterior;
        // transformar em ArrayList aqui para não quebrar chamadas existentes.
        java.util.ArrayList<Musica> lista = new java.util.ArrayList<>();
        for (Musica m : copia) lista.add(m);
        return lista;
    }

    public void setMusicas(java.util.ArrayList<Musica> musicas) {
        if (musicas == null) return;
        this.musicas = new Musica[Math.max(CAPACIDADE_INICIAL, musicas.size())];
        this.tamanho = 0;
        for (Musica m : musicas) {
            if (m != null) this.musicas[this.tamanho++] = m;
        }
    }

    public void adicionarMusica(Musica musica){
        if (musica == null) return;
        if (this.tamanho == this.musicas.length) {
            Musica[] novo = new Musica[this.musicas.length + CAPACIDADE_INICIAL];
            for (int i = 0; i < this.musicas.length; i++) novo[i] = this.musicas[i];
            this.musicas = novo;
        }
        this.musicas[this.tamanho++] = musica;
    }

    public boolean removerMusica(Musica musica) {
        if (musica == null) return false;
        for (int i = 0; i < this.tamanho; i++) {
            if (this.musicas[i].equals(musica)) {
                // shift left
                for (int j = i; j < this.tamanho - 1; j++) this.musicas[j] = this.musicas[j+1];
                this.musicas[--this.tamanho] = null;
                return true;
            }
        }
        return false;
    }

    public Musica buscarPorTitulo(String titulo) {
        if (titulo == null) return null;
        for (int i = 0; i < this.tamanho; i++) {
            if (this.musicas[i] != null && titulo.equals(this.musicas[i].getTitulo())) return this.musicas[i];
        }
        return null;
    }

    public Musica[] listarMusicas(){
        Musica[] copia = new Musica[this.tamanho];
        for (int i = 0; i < this.tamanho; i++) copia[i] = this.musicas[i];
        return copia;
    }

    public int getQuantidade(){
        return this.tamanho;
    }
}
