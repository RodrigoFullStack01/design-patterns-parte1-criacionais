public class BotaoIOS implements Botao {
    @Override
    public void renderizar() {
        System.out.println("[iOS] Botão renderizado no estilo UIButton (iOS HIG).");
    }

    @Override
    public void clicar() {
        System.out.println("[iOS] Botão clicado com haptic feedback.");
    }
}
