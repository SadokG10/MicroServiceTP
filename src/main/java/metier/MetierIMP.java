package metier;

import dao.DaoIMP;
import dao.IDao;

public class MetierIMP implements IMetier{
    private IDao dao;
    @Override
    public double calcul() {
        double valeur = dao.getValue();
        return valeur*5;
    }

    public void setDao(IDao dao) {
        this.dao = dao;
    }
}
