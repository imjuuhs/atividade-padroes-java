package br.com.atividade.abstractfactory;

public interface UIFactory {
    Botao criarBotao();
    CampoTexto criarCampoTexto();
    Janela criarJanela();
}
