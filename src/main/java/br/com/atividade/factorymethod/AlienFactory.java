package br.com.atividade.factorymethod;

public class AlienFactory extends PersonagemFactory {

    @Override
    public Personagem criarPersonagem() {
        return new Alien();
    }
}
