package br.com.yasmin.rpg.modelos;

public class Mago extends  Personagem{
    private int mana;
    private String poder_especial = "Magia de vento";
    public Mago(String nome, int nivel, int vida, int mana) {
        super(nome, nivel, vida);
        this.mana = mana;

    }
    @Override
    public String atacar() {
        return "Mago lança bola de fogo";
    }
    public String usarMagia()
    {
        return "Mago usa magia poderosa";
    }

    @Override
    public String getPoder_especial() {
        return this.poder_especial;
    }
}
