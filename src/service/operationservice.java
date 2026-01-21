package budget.service;

import java.util.Scanner;
import fr.budget.data.BudgetData;
import fr.budget.model.*;

public class OperationService {

    public static void ajouterOperation(Scanner sc) {
        if (BudgetData.nbOperations >= BudgetData.MAX_OPS) {
            System.out.println("Tableau plein !");
            return;
        }

        System.out.println("1. Recette  2. Dépense");
        int t = MenuService.lireChoix(sc);
        BudgetData.types[BudgetData.nbOperations] =
                (t == 1) ? TypeOperation.RECETTE : TypeOperation.DEPENSE;

        double montant;
        do {
            System.out.print("Montant : ");
            while (!sc.hasNextDouble()) {
                System.out.println("Invalide.");
                sc.next();
            }
            montant = sc.nextDouble();
            sc.nextLine();
        } while (montant <= 0);
        BudgetData.montants[BudgetData.nbOperations] = montant;

        for (int i = 0; i < Categorie.values().length; i++)
            System.out.println((i + 1) + ". " + Categorie.values()[i]);

        int c = MenuService.lireChoix(sc);
        BudgetData.categories[BudgetData.nbOperations] = Categorie.values()[c - 1];

        String lib;
        do {
            System.out.print("Libellé : ");
            lib = sc.nextLine();
        } while (lib.length() < 3 || lib.length() > 40);

        BudgetData.libelles[BudgetData.nbOperations] = lib;
        BudgetData.nbOperations++;

        System.out.println("Opération ajoutée.");
    }

    public static void afficherHistorique() {
        for (int i = 0; i < BudgetData.nbOperations; i++) {
            afficher(i);
        }
    }

    public static void filtrerHistorique(Scanner sc) {
        System.out.println("1. Type  2. Catégorie");
        int choix = MenuService.lireChoix(sc);

        if (choix == 1) {
            System.out.println("1. Recette  2. Dépense");
            int t = MenuService.lireChoix(sc);
            for (int i = 0; i < BudgetData.nbOperations; i++)
                if ((t == 1 && BudgetData.types[i] == TypeOperation.RECETTE) ||
                    (t == 2 && BudgetData.types[i] == TypeOperation.DEPENSE))
                    afficher(i);
        }
    }

    private static void afficher(int i) {
        System.out.printf("[%d] %s | %s | %s | %.2f €%n",
                i,
                BudgetData.types[i],
                BudgetData.categories[i],
                BudgetData.libelles[i],
                BudgetData.montants[i]);
    }
}
