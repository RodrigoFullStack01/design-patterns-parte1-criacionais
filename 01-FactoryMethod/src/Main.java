public class Main {
    public static void main(String[] args) {
        CriadorPersonagem[] criadores = {
            new CriadorZumbi(),
            new CriadorRobo(),
            new CriadorAlien()
        };

        for (CriadorPersonagem criador : criadores) {
            criador.iniciarPersonagem();
        }
    }
}
