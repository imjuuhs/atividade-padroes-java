package br.com.atividade.factorymethod;

public abstract class PersonagemFactory {

    public abstract Personagem criarPersonagem();

    public void executarPersonagem() {
        Personagem personagem = criarPersonagem();
        personagem.movimentar();
        personagem.atacar();
    }
}
