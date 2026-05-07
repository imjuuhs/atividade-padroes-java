package br.com.atividade.abstractfactory;

public class AplicativoMobile {

    private final Botao botao;
    private final CampoTexto campoTexto;
    private final Janela janela;

    public AplicativoMobile(UIFactory factory) {
        this.botao = factory.criarBotao();
        this.campoTexto = factory.criarCampoTexto();
        this.janela = factory.criarJanela();
    }

    public void renderizarInterface() {
        janela.renderizar();
        campoTexto.renderizar();
        botao.renderizar();
    }
}
