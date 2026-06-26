public class FabricaAndroid implements FabricaUI {
    @Override
    public Botao criarBotao() {
        return new BotaoAndroid();
    }

    @Override
    public CampoTexto criarCampoTexto() {
        return new CampoTextoAndroid();
    }

    @Override
    public Janela criarJanela() {
        return new JanelaAndroid();
    }
}
