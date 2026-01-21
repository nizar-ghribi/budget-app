package budget.service;

import java.util.Scanner;
import fr.budget.data.BudgetData;

public class RechercheService {

    public static void rechercher(Scanner sc) {
        String mot;
        do {
            System.out.print("Mot-clé : ");
            mot = sc.nextLine();
        } while (mot.length() < 3);

        int count = 0;
        for (int i = 0; i < BudgetData.nbOperations; i++) {
            if (BudgetData.libelles[i].toLowerCase().contains(mot.toLowerCase())) {
                System.out.println(BudgetData.libelles[i] + " - " + BudgetData.montants[i]);
                count++;
            }
        }
        System.out.println("Total trouvé : " + count);
    }
}
