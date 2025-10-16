package presentation;

import dao.DaoIMP;
import metier.MetierIMP;

public class PresentationStatique {
    private static final DaoIMP dao = new DaoIMP();
    private static final MetierIMP metier = new MetierIMP();
    static {
        metier.setDao(dao);
    }

    public static void main(String[] args) {
        double resultat = metier.calcul();
        System.out.println("Resultat du calcul: " + resultat);
    }
}
