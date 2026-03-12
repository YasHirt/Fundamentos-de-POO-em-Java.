package br.com.yasmin.rpg.modelos;

public class Arqueiro extends Personagem{
    int pontos_destreza;
    public Arqueiro(String nome, int nivel, int vida, int pontos_destreza) {
        super(nome, nivel, vida);
        this.pontos_destreza = pontos_destreza;
    }

    @Override
    public String atacar() {
        return "Arqueiro atacando com flechas";
    }
}
