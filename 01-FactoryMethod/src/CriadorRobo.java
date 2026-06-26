public class CriadorRobo extends CriadorPersonagem {
    @Override
    public Personagem criarPersonagem() {
        return new Robo();
    }
}
