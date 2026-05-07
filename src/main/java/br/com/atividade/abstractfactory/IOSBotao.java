package br.com.atividade.abstractfactory;

public class IOSBotao implements Botao {

    @Override
    public void renderizar() {
        System.out.println("Renderizando botao no estilo iOS.");
    }
}
