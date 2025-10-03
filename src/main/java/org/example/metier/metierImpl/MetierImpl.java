package org.example.metier.metierImpl;

import org.example.dao.IDao;
import org.example.metier.IMetier;

public class MetierImpl implements IMetier {

    private IDao dao;

    @Override
    public double calcul() {
        return dao.getData() * 2;
    }

    public void setDao(IDao dao) {
        this.dao = dao;
    }
}
