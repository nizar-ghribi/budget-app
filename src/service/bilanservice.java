package budget.service;

import fr.budget.data.BudgetData;
import fr.budget.model.TypeOperation;

public class BilanService {

    public static void afficherBilan() {
        double rec = 0, dep = 0;

        for (int i = 0; i < BudgetData.nbOperations; i++) {
            if (BudgetData.types[i] == TypeOperation.RECETTE)
                rec += BudgetData.montants[i];
            else
                dep += BudgetData.montants[i];
        }

        double solde = rec - dep;

        System.out.println("\n--- BILAN ---");
        System.out.println("Recettes : " + rec);
        System.out.println("Dépenses : " + dep);
        System.out.println("Solde : " + solde);

        System.out.println(solde < 0
                ? "⚠ Solde négatif"
                : "✔ Budget sain");
    }
}
