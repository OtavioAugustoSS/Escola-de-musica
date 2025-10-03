public class Escola_de_musica {
    public static void Main(String[] args) {

        Instrumento_musical[] orquestra = new Instrumento_musical[4];

      
        orquestra[0] = new Piano();
        orquestra[1] = new Violao();
        orquestra[2] = new Saxofone();
        orquestra[3] = new Bateria();

        
        System.out.println("Informações dos instrumentos:");
        for (InstrumentoMusical instrumento : orquestra) {
            instrumento.mostrarInfo();
        }

     
        System.out.println("\nAfinando os instrumentos...");
        for (InstrumentoMusical instrumento : orquestra) {
            instrumento.afinar();
        }

        
        System.out.println("\nA orquestra começa a tocar!");
        for (InstrumentoMusical instrumento : orquestra) {
            instrumento.tocar();
        }
    }
}