public class Robo extends Personagem {
    @Override
    public void atacar() {
        System.out.println("Robô ataca: dispara laser!");
    }

    @Override
    public void movimentar() {
        System.out.println("Robô se movimenta: desliza sobre rodas.");
    }
}
