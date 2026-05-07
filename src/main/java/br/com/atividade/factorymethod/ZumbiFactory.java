package br.com.atividade.factorymethod;

public class ZumbiFactory extends PersonagemFactory {

    @Override
    public Personagem criarPersonagem() {
        return new Zumbi();
    }
}
