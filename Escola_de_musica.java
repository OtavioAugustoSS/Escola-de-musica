public class Escola_de_musica {
    public static void main(String[] args) {

        Instrumento_musical[] banda = new Instrumento_musical[4];

      
        banda[0] = new Piano("Piano de Cauda", "Madeira", 88);
        banda[1] = new Violao("Violão Clássico", "Nylon", 6);
        banda[2] = new Saxofone("Saxofone Alto", "Latão", "Alto");
        banda[3] = new Bateria("Bateria Acústica", "Vários", 5);

        
        System.out.println("--- Informações dos instrumentos ---");
        for (Instrumento_musical instrumento : banda) {
            instrumento.mostrarInformacoes();
            System.out.println(); 
        }

     
        System.out.println("\n--- Afinando os instrumentos... ---");
        for (Instrumento_musical instrumento : banda) {
            instrumento.afinar();
        }

        
        System.out.println("\n--- A orquestra começa a tocar! ---");
        for (Instrumento_musical instrumento : banda) {
            instrumento.tocar();
            System.out.println();
        }
    }
}