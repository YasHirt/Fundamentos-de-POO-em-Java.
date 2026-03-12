package br.com.yasmin.rpg.principal_testes;

import br.com.yasmin.rpg.modelos.Mago;
import br.com.yasmin.rpg.modelos.Personagem;

public class Main {
    public static void main(String[] args) {
        Personagem p = new Mago("Frieren", 1, 10, 100);
        Mago m = new Mago("Fern", 1, 10, 50);
        System.out.println(p.atacar()); //Polimorfismo dinâmico
        System.out.println(p.getPoder_especial()); //Explicar no readMe que é impresso o atributo da mãe porque atributos não são polimórficos, porém se mago fizesse um override, seria impresso o atributo de mago. Aqui tem field hiding e shadowing

        System.out.println(m.atacar()); //polimorfismo
        System.out.println(m.apresentacao()); //herança
        //p.usarMagia() (Explicar no readMe que essa linha não funciona porque a execução do método é decidida pelo tipo da variável (referencia)
        if (p instanceof Mago) {
            ( (Mago) p).usarMagia();
            //Agora funciona, por conta de downcasting
        }
    }
}