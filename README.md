# Rpg - Java Basics
## Introdução

Este projeto foi desenvolvido exclusivamente com fins didáticos, com o objetivo de demonstrar conceitos fundamentais de Programação Orientada a Objetos (POO) utilizando Java.
Algumas partes do código foram intencionalmente escritas de forma menos eficiente ou pouco convencional, para que determinados comportamentos da linguagem possam ser observados de maneira mais clara. O objetivo principal é explorar e visualizar na prática conceitos importantes da orientação a objetos, como herança, polimorfismo, upcasting, downcasting e shadowing de atributos.

## Conceitos Demonstrados

Este projeto demonstra os seguintes conceitos de orientação a objetos em Java:

- Herança
- Polimorfismo dinâmico
- Upcasting e Downcasting
- Shadowing de atributos
- Diferença entre tipo de referência e tipo de objeto

## Resumo do Projeto

O projeto consiste em uma pequena simulação de personagens de RPG.

A classe base do sistema é:
````
public class Personagem
````

Ela representa um personagem genérico do jogo e contém atributos comuns como:

- nome

- nível

- vida

- poderEspecial

A partir dela, foram criadas três subclasses:
````
public class Mago extends Personagem
public class Guerreiro extends Personagem
public class Arqueiro extends Personagem
````
Cada subclasse possui comportamentos ou atributos específicos que diferenciam os tipos de personagens.

Além dessas classes, existe também a classe:

````
public class Arena
````

A classe Arena representa um ambiente onde dois personagens podem lutar entre si. Ela recebe dois objetos do tipo Personagem como parâmetros, demonstrando o uso de polimorfismo, já que qualquer subclasse de Personagem pode participar da luta.

# Início das Explicações: 
## Diferença entre tipo de referência e tipo de objeto

Para compreender o funcionamento do polimorfismo em Java, é fundamental entender a diferença entre:
***
Tipo da referência (tipo da variável)

Tipo do objeto
***
Observe as seguintes linhas do método main:
````
Personagem p = new Mago("Frieren", 1, 10, 100);
Mago m = new Mago("Fern", 1, 10, 50);
````
***
Personagem p = new Mago(...)

Tipo da referência: Personagem

Tipo do objeto: Mago
***
Mago m = new Mago(...)

Tipo da referência: Mago

Tipo do objeto: Mago
***

O tipo da referência determina quais métodos podem ser acessados, o tipo do objeto determina qual implementação será executada. Isto é:

p pode executar todos os métodos que existem em Personagem

se Mago tiver uma implementação própria, ela será utilizada

se apenas Mago souber fazer algo, p não terá acesso a esse comportamento
## Polimorfismo Dinâmico

Observe a seguinte linha:
````
System.out.println(p.atacar());
````
O método atacar() existe tanto na classe Personagem quanto na classe Mago.
Lembrando que p possui Personagem como tipo de referência e Mago como tipo do objeto, ou seja, o acesso é ditado por Personagem, a implementação é ditada por Mago.

Assim, já que o tipo de objeto é um Mago, a implementação executada será:
````
Mago lança bola de fogo
````
Justamente a implementação presente na classe Mago.
Esse comportamento é chamado de:

*Polimorfismo dinâmico*

Isso significa que a decisão sobre qual método executar acontece em tempo de execução, com base no tipo real do objeto.

 Por que p.usarMagia() não funciona?

Considere a seguinte linha comentada no código:
````
// p.usarMagia();
````
Essa linha não compila.

O motivo é que o método usarMagia() existe apenas na classe Mago, e não na classe Personagem.

Como o tipo da referência é Personagem, o compilador entende que esse método não existe.

Mesmo que o objeto real seja um Mago, o compilador não permite a chamada, pois quem define quais métodos podem ser acessados é o tipo da referência.

## Shadowing de atributos

A linha abaixo é uma das mais interessantes do projeto:
````
System.out.println(p.getPoderEspecial());
````
No projeto, o atributo poderEspecial existe tanto na classe Personagem quanto na classe Mago.

Podemos imaginar o objeto Mago na memória de forma simplificada assim:
~~~~
Objeto Mago
├── nome
├── nivel
├── vida
├── poderEspecial (da classe Personagem)
├── mana
└── poderEspecial (da classe Mago)
~~~~
Isso acontece porque a subclasse declarou um novo atributo com o mesmo nome, o que gera um fenômeno chamado:

Shadowing de atributos

É importante entender que atributos não são polimórficos em Java. Ou seja, o acesso a atributos é resolvido estaticamente, com base na classe onde o método que os acessa está definido.

No código atual, o método getPoderEspecial() está definido na classe Personagem, e a subclasse Mago não sobrescreve esse método.

Por isso, ao executar:
````
System.out.println(p.getPoderEspecial());
````
o valor retornado será o poderEspecial definido na classe Personagem.

O que aconteceria com override?

Se a subclasse Mago sobrescrevesse o método:
````
@Override
public String getPoderEspecial() {
return this.poderEspecial;
}
````
então o método executado seria o da subclasse.

Nesse caso, o valor impresso seria o poder especial do Mago, demonstrando novamente o funcionamento do polimorfismo em métodos.
Assim, é fácil ver que atributos e métodos são herdados, *atributos não são polimórficos, métodos sim.*
atributos são, de certa maneira, "redeclarados"

## Curiosidade: acesso a atributos e tipo de referência

No projeto, o atributo mana da classe Mago foi declarado como público para demonstrar um comportamento interessante.

Considere a seguinte linha comentada:
````
// System.out.println(p.mana);
````
Essa linha não compila.

Isso acontece porque o tipo da referência é Personagem, e a classe Personagem não possui o atributo mana.

Mesmo que o objeto real seja um Mago (que possui esse atributo), o compilador não permite o acesso.

Isso reforça novamente a regra:

*O tipo da referência determina o que pode ser acessado.*

Para acessar membros específicos da subclasse, seria necessário realizar um downcasting.

Exemplo:
````
Mago mago = (Mago) p;
System.out.println(mago.mana);
````
Nesse caso, a referência passa a ser tratada como um Mago, permitindo o acesso aos seus atributos específicos.
## Herança
A próxima linha demonstra um dos conceitos iniciais de POO, o conceito de herança:

````
  System.out.println(m.apresentacao());
````
Recordamos que o objeto m possui Mago como *tipo de referência* e como *tipo de objeto*, ou seja, implementação e escopo de métodos e atributos são definidos por Mago.
No entanto, a classe Mago não possui explicitamente o método apresentacao().

O código compila normalmente justamente porque Mago é classe filha de Personagem, tendo, assim, herdado o método apresentação().

A implementação é da classe Personagem porque Mago não fez um @override, se assim tivesse feito, Mago definiria a implementação de apresentação().

## Downcasting
Recordemos a seguinte linha de código comentada:
````
//p.usarMagia();
````
O objeto p possui Personagem como *tipo de referência* (Define acesso/escopo) e Mago como *tipo real do objeto.*
Visto que usarMagia() existe apenas em Mago, é natural que a linha comentada não compile, uma vez que o tipo de Referência (Personagem), não conhece tal método.
No entanto, há uma maneira de tratar esse objeto como sendo do tipo *Mago*.

## Conhecendo o instanceof:
A palavra reservada (operador) instanceof serve para verificar se o objeto é instância da classe ou de alguma subclasse dela.
Exemplo:
````
System.out.println(p instanceof Mago);
System.out.println(p instanceof Personagem);
````
O resultado de ambas as linhas de código é true.
Pelo tipo real do objeto ser *Mago*, apesar do tipo de referência ser *Personagem*, a classe do objeto ainda é Mago.
````
System.out.println(p.getClass());
````
retorna
````
class br.com.yasmin.rpg.modelos.Mago
````
Bom, verificamos com segurança que o objeto p, pertencente a classe Mago, é uma instância de Mago, apesar do tipo da variável ser Personagem.
Assim, podemos realizar o *Downcasting* que consiste em tratar p como se o tipo de referência fosse Mago. Dessa maneira, teremos acesso aos métodos implementados apenas em Mago.
````
 if (p instanceof Mago) {
   System.out.println(( (Mago) p).usarMagia());
   }
````
Resultado:
````
Mago usa magia poderosa
````
## Possíveis melhorias para próximas versões

Este projeto foi desenvolvido com foco didático, demonstrando conceitos fundamentais da Programação Orientada a Objetos em Java.

No entanto, existem diversas melhorias e evoluções possíveis que poderiam tornar o design do sistema mais robusto e mais próximo de um projeto real.

Algumas dessas melhorias estão planejadas para versões futuras do projeto.

---

### Classes Abstratas

Atualmente, a classe `Personagem` pode ser instanciada diretamente:

````
Personagem p = new Personagem(...);
````

Entretanto, em um sistema de RPG real, normalmente não faz sentido existir um *"Personagem genérico"*.

Uma possível melhoria seria transformar `Personagem` em uma **classe abstrata**:

````
public abstract class Personagem

````
Com isso:

- a classe não poderia mais ser instanciada diretamente
- passaria a funcionar apenas como **base para subclasses**
- certos métodos poderiam ser declarados como **abstratos**, obrigando cada subclasse a fornecer sua própria implementação

---

### Interfaces

Outra evolução natural do projeto seria a introdução de **interfaces**.

Interfaces permitem definir **comportamentos que diferentes classes podem compartilhar**, independentemente da hierarquia de herança.

Por exemplo, poderíamos criar uma interface como:

````
public interface Conjurador {
void usarMagia();
}
````

Nesse caso, qualquer classe que implemente essa interface seria capaz de usar magia.

Isso permitiria que outros personagens mágicos também existissem no futuro, como:

- `Feiticeiro`
- `Clérigo`
- `Necromante`

---

### Métodos Estáticos

Outra possível melhoria seria a introdução de *métodos estáticos* para representar comportamentos que pertencem à classe como um todo, e não a um objeto específico.


---

### Evolução contínua
Novas versões podem incluir outros conceitos importantes da orientação a objetos, como:

- classes abstratas
- interfaces
- métodos estáticos
- melhores práticas de encapsulamento
- padrões de projeto simples

O objetivo é que o projeto evolua gradualmente conforme novos conceitos forem sendo estudado.

