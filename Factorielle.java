import java.util.Scanner;

public class Factorielle {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Entrez un entier : ");
        int n = sc.nextInt();
        
        int factorielle = 1;
        
        if (n < 0) {
            System.out.println("La factorielle n'existe pas pour les nombres négatifs.");
        } else {
            for (int i = 1; i <= n; i++) {
                factorielle = factorielle * i;
            }
            
            System.out.println("La factorielle de " + n + " est : " + factorielle);
        }
        
        sc.close();
    }
}