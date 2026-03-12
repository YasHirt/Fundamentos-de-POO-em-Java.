package br.com.yasmin.rpg.modelos;

public class Mago extends  Personagem{
    public int mana; //Deixei público para uma demonstração
    private String poderEspecial = "Magia de vento";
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
    public int getMana()
    {
        return mana;
    }

//    @Override
//    public String getPoderespecial() {
//        return poderEspecial;
//   }
}
