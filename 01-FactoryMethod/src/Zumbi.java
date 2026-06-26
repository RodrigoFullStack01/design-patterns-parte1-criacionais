public class Zumbi extends Personagem {
    @Override
    public void atacar() {
        System.out.println("Zumbi ataca: morde o inimigo!");
    }

    @Override
    public void movimentar() {
        System.out.println("Zumbi se movimenta: arrasta os pés lentamente.");
    }
}
