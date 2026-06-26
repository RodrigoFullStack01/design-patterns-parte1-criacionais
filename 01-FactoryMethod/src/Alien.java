public class Alien extends Personagem {
    @Override
    public void atacar() {
        System.out.println("Alien ataca: lança ácido no inimigo!");
    }

    @Override
    public void movimentar() {
        System.out.println("Alien se movimenta: levita pelo ar.");
    }
}
