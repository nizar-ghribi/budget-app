package budget.data;

import budget.model.*;

public class BudgetData {

    public static final int MAX_OPS = 100;

    public static TypeOperation[] types = new TypeOperation[MAX_OPS];
    public static double[] montants = new double[MAX_OPS];
    public static Categorie[] categories = new Categorie[MAX_OPS];
    public static String[] libelles = new String[MAX_OPS];

    public static int nbOperations = 0;
}
