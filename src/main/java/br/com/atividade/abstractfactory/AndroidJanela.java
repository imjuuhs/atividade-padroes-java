package br.com.atividade.abstractfactory;

public class AndroidJanela implements Janela {

    @Override
    public void renderizar() {
        System.out.println("Renderizando janela no estilo Android.");
    }
}
