public class CriadorAlien extends CriadorPersonagem {
    @Override
    public Personagem criarPersonagem() {
        return new Alien();
    }
}
