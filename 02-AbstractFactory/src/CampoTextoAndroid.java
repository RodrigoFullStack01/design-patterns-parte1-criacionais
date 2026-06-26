public class CampoTextoAndroid implements CampoTexto {
    @Override
    public void renderizar() {
        System.out.println("[Android] Campo de texto renderizado com estilo EditText.");
    }

    @Override
    public void digitar(String texto) {
        System.out.println("[Android] Digitando: " + texto);
    }
}
