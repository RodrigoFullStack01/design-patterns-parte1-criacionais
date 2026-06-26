public class JanelaIOS implements Janela {
    @Override
    public void renderizar() {
        System.out.println("[iOS] Janela renderizada como UIViewController.");
    }

    @Override
    public void fechar() {
        System.out.println("[iOS] Janela fechada com animação modal dismiss.");
    }
}
