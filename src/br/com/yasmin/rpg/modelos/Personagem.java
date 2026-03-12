package br.com.yasmin.rpg.modelos;

public class Personagem {
    private String nome;
    private int nivel;
    private int vida;
    private String poder_especial = "Bloqueado";


    public Personagem(String nome, int nivel, int vida) {
        this.nome = nome;
        this.nivel = nivel;
        this.vida = vida;
    }
    public String getNome() {
        return nome;
    }
    public int getNivel() {
        return nivel;
    }
    public String atacar()
    {
        return "Personagem atacando";
    }
    public String apresentacao()
    {
        return "Oi, eu sou um personagem";
    }
    public String getPoder_especial() {
        return poder_especial;
    }
}
