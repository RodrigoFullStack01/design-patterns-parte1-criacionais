public class FabricaIOS implements FabricaUI {
    @Override
    public Botao criarBotao() {
        return new BotaoIOS();
    }

    @Override
    public CampoTexto criarCampoTexto() {
        return new CampoTextoIOS();
    }

    @Override
    public Janela criarJanela() {
        return new JanelaIOS();
    }
}
