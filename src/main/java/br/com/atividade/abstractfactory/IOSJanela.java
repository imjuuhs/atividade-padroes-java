package br.com.atividade.abstractfactory;

public class IOSJanela implements Janela {

    @Override
    public void renderizar() {
        System.out.println("Renderizando janela no estilo iOS.");
    }
}
