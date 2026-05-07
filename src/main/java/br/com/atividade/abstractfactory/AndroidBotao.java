package br.com.atividade.abstractfactory;

public class AndroidBotao implements Botao {

    @Override
    public void renderizar() {
        System.out.println("Renderizando botao no estilo Android.");
    }
}
