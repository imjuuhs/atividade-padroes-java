package br.com.atividade.factorymethod;

public class Alien implements Personagem {

    @Override
    public void atacar() {
        System.out.println("Alien ataca usando energia alienigena.");
    }

    @Override
    public void movimentar() {
        System.out.println("Alien se movimenta rapidamente pelo mapa.");
    }
}
