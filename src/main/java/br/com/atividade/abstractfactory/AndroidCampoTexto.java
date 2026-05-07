package br.com.atividade.abstractfactory;

public class AndroidCampoTexto implements CampoTexto {

    @Override
    public void renderizar() {
        System.out.println("Renderizando campo de texto no estilo Android.");
    }
}
