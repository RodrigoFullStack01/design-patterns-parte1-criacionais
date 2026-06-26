public class CriadorZumbi extends CriadorPersonagem {
    @Override
    public Personagem criarPersonagem() {
        return new Zumbi();
    }
}
