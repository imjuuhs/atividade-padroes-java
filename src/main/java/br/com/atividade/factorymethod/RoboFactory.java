package br.com.atividade.factorymethod;

public class RoboFactory extends PersonagemFactory {

    @Override
    public Personagem criarPersonagem() {
        return new Robo();
    }
}
