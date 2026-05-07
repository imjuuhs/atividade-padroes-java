package br.com.atividade.abstractfactory;

public class IOSCampoTexto implements CampoTexto {

    @Override
    public void renderizar() {
        System.out.println("Renderizando campo de texto no estilo iOS.");
    }
}
