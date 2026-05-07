package br.com.atividade.abstractfactory;

public class IOSFactory implements UIFactory {

    @Override
    public Botao criarBotao() {
        return new IOSBotao();
    }

    @Override
    public CampoTexto criarCampoTexto() {
        return new IOSCampoTexto();
    }

    @Override
    public Janela criarJanela() {
        return new IOSJanela();
    }
}
