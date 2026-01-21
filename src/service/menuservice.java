package budget.service;

import java.util.Scanner;

public class MenuService {

    public static void afficherMenu() {
    	System.out.println("\n=================================");
    	System.out.println("      GESTIONNAIRE DE BUDGET");
    	System.out.println("=================================");
    	System.out.println(" 1. Ajouter une opération");
    	System.out.println(" 2. Afficher le bilan");
    	System.out.println(" 3. Afficher l'historique");
    	System.out.println(" 4. Filtrer l'historique");
    	System.out.println(" 5. Rechercher");
    	System.out.println("---------------------------------");
    	System.out.println(" 0. Quitter");
    	System.out.println("---------------------------------");
    	System.out.print(" ➜ Votre choix : ");

    }

    public static int lireChoix(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.println("Saisie invalide.");
            sc.next();
        }
        int choix = sc.nextInt();
        sc.nextLine();
        return choix;
    }

    public static void executerChoix(int choix, Scanner sc) {
        switch (choix) {
            case 1 -> OperationService.ajouterOperation(sc);
            case 2 -> BilanService.afficherBilan();
            case 3 -> OperationService.afficherHistorique();
            case 4 -> OperationService.filtrerHistorique(sc);
            case 5 -> RechercheService.rechercher(sc);
            case 0 -> System.out.println("Au revoir !");
            default -> System.out.println("Choix invalide.");
        }
    }
}
