// Creator abstrato — define o Factory Method
public abstract class CriadorPersonagem {

    // Factory Method: subclasses decidem qual personagem criar
    public abstract Personagem criarPersonagem();

    // Método de template que usa o personagem criado
    public void iniciarPersonagem() {
        Personagem p = criarPersonagem();
        System.out.println("=== Personagem criado ===");
        p.movimentar();
        p.atacar();
        System.out.println();
    }
}
