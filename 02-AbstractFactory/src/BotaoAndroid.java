public class BotaoAndroid implements Botao {
    @Override
    public void renderizar() {
        System.out.println("[Android] Botão renderizado no estilo Material Design.");
    }

    @Override
    public void clicar() {
        System.out.println("[Android] Botão clicado com ripple effect.");
    }
}
