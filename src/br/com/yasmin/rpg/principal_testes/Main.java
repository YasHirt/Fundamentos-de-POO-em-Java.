package br.com.yasmin.rpg.principal_testes;

import br.com.yasmin.rpg.modelos.Mago;
import br.com.yasmin.rpg.modelos.Personagem;

public class Main {
    public static void main(String[] args) {
        Personagem p = new Mago("Frieren", 1, 10, 100);
        Mago m = new Mago("Fern", 1, 10, 50);

        System.out.println(p.atacar()); //Polimorfismo dinâmico

        //p.usarMagia() //Quem define o acesso é o tipo de referência.

        System.out.println(p.getPoderespecial()); //field hiding e shadowing

        //System.out.println(p.mana); -> Não funciona porque quem define o acesso é o tipo de referência

        System.out.println(m.apresentacao()); //herança

        if (p instanceof Mago) {
            System.out.println(( (Mago) p).usarMagia());
            //Agora funciona, por conta de downcasting
        }
        System.out.println(p instanceof Mago);
        System.out.println(p instanceof Personagem);
        System.out.println(p.getClass());
    }
}