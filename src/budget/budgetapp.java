package budget;

import java.util.Scanner;
import budget.service.MenuService;

public class BudgetApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choix;

        do {
            MenuService.afficherMenu();
            choix = MenuService.lireChoix(sc);
            MenuService.executerChoix(choix, sc);
        } while (choix != 0);

        sc.close();
    }
}
