public class CampoTextoIOS implements CampoTexto {
    @Override
    public void renderizar() {
        System.out.println("[iOS] Campo de texto renderizado com estilo UITextField.");
    }

    @Override
    public void digitar(String texto) {
        System.out.println("[iOS] Digitando: " + texto);
    }
}
