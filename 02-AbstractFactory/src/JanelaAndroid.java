public class JanelaAndroid implements Janela {
    @Override
    public void renderizar() {
        System.out.println("[Android] Janela renderizada como Activity.");
    }

    @Override
    public void fechar() {
        System.out.println("[Android] Janela fechada com animação slide-down.");
    }
}
