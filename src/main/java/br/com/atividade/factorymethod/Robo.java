package br.com.atividade.factorymethod;

public class Robo implements Personagem {

    @Override
    public void atacar() {
        System.out.println("Robo ataca usando disparos de laser.");
    }

    @Override
    public void movimentar() {
        System.out.println("Robo se movimenta de forma mecanica e precisa.");
    }
}
