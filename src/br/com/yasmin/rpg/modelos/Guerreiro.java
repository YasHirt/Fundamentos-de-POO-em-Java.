package br.com.yasmin.rpg.modelos;

public class Guerreiro extends Personagem {
    private int forca;

    public Guerreiro(String nome, int nivel, int vida, int forca) {
        super(nome, nivel, vida);
        this.forca = forca;
    }

    @Override
    public String atacar()
    {
        return "Guerreiro ataca com a espada";
    }
    public String golpePesado()
    {
        return "Guerreiro usa golpe pesado";
    }

}
