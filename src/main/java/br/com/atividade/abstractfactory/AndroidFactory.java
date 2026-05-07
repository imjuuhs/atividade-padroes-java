package br.com.atividade.abstractfactory;

public class AndroidFactory implements UIFactory {

    @Override
    public Botao criarBotao() {
        return new AndroidBotao();
    }

    @Override
    public CampoTexto criarCampoTexto() {
        return new AndroidCampoTexto();
    }

    @Override
    public Janela criarJanela() {
        return new AndroidJanela();
    }
}
