package br.com.atividade.factorymethod;

public class Zumbi implements Personagem {

    @Override
    public void atacar() {
        System.out.println("Zumbi ataca mordendo o jogador.");
    }

    @Override
    public void movimentar() {
        System.out.println("Zumbi se movimenta lentamente pelo cenario.");
    }
}
