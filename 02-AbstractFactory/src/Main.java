public class Main {
    public static void main(String[] args) {
        System.out.println("=== Plataforma Android ===");
        FabricaUI fabricaAndroid = new FabricaAndroid();
        Aplicativo appAndroid = new Aplicativo(fabricaAndroid);
        appAndroid.executar();

        System.out.println("=== Plataforma iOS ===");
        FabricaUI fabricaIOS = new FabricaIOS();
        Aplicativo appIOS = new Aplicativo(fabricaIOS);
        appIOS.executar();
    }
}
