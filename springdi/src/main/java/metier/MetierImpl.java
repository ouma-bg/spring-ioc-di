package metier;

import dao.IDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("metier")
public class MetierImpl implements IMetier {

    @Autowired
    @Qualifier("dao")  // Changer en "dao2" pour utiliser DaoImpl2
    private IDao dao;

    @Override
    public double calcul() {
        return dao.getValue() * 2;
    }

    // Setter pour injection par setter (utilisé dans les tests et XML)
    public void setDao(IDao dao) {
        this.dao = dao;
    }
}
