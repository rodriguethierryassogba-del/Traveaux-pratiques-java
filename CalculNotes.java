
    import java.util.Scanner;

public class CalculNotes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Demander la première note
        System.out.print("Entrez la première note : ");
        double note1 = sc.nextDouble();

        // Demander la deuxième note
        System.out.print("Entrez la deuxième note : ");
        double note2 = sc.nextDouble();

        // Calculs
        double somme = note1 + note2;
        double difference = note1 - note2;
        double multiplication = note1 * note2;

        // Affichage des résultats
        System.out.println("Somme : " + somme);
        System.out.println("Différence : " + difference);
        System.out.println("Multiplication : " + multiplication);

        sc.close();
    }
}
    

