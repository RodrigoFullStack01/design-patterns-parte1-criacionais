// Cliente — usa apenas a interface FabricaUI, sem depender de classes concretas
public class Aplicativo {
    private final Botao botao;
    private final CampoTexto campoTexto;
    private final Janela janela;

    public Aplicativo(FabricaUI fabrica) {
        this.botao = fabrica.criarBotao();
        this.campoTexto = fabrica.criarCampoTexto();
        this.janela = fabrica.criarJanela();
    }

    public void executar() {
        janela.renderizar();
        campoTexto.renderizar();
        campoTexto.digitar("Olá, mundo!");
        botao.renderizar();
        botao.clicar();
        janela.fechar();
        System.out.println();
    }
}
