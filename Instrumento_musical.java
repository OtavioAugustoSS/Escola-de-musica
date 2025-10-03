public abstract class Instrumento_musical {
    private String nome;
    private String material;

    public Instrumento_musical(String nome, String material) {
        this.nome = nome;
        this.material = material;
    }

    public abstract void tocar();

    public void afinar() {
        System.out.println("Afinando o instrumento " + nome + "...");
    }

    public void mostrarInformacoes() {
        System.out.println("Instrumento: " + nome);
        System.out.println("Material: " + material);
    }

    public String getNome(){ return nome;
    }
    public String getMaterial () { return material;
    }
}
