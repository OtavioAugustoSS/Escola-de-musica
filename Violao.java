public class Violao extends Instrumento_musical {
    private int numeroCordas;

    public Violao(String nome, String material, int numeroCordas) {
        super(nome, material);
        this.numeroCordas = numeroCordas;
    }
    
    @Override
    public void tocar () {
        System.out.println("Tocando notas suaves no " + getNome() + " com " + numeroCordas + " cordas.");
        System.out.println("Dedilhando uma melodia romântica no violão.");
    }

    @Override
    public void afinar() {
        super.afinar();
        System.out.println("Ajustando a tensão das " + numeroCordas + " cordas.");
    }

    @Override
    public void mostrarInformacoes() {
        super.mostrarInformacoes();
        System.out.println("Número de cordas: " + numeroCordas);
    }

    public int getNumeroCordas() {
        return numeroCordas;
    }
}
