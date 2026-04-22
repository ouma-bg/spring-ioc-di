package metier;

import dao.IDao;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * Couche métier — NE PAS MODIFIER pour tout le TP.
 * Illustre le principe OCP : ouvert à l'extension, fermé à la modification.
 *
 * L'implémentation IDao injectée est choisie UNIQUEMENT par la configuration
 * externe (profil, @Primary, alias @Bean, ou propriété app.properties).
 */
@Component("metier")
public class MetierImpl implements IMetier {

    @Autowired
    private IDao dao;   // pas de @Qualifier : le choix vient de la config

    /**
     * Trace non intrusive : affiche quelle implémentation est réellement injectée.
     * Utile pour le débogage / démonstration en TP.
     */
    @PostConstruct
    private void init() {
        System.out.println("[TRACE] DAO injecté = " + dao.getClass().getSimpleName());
    }

    @Override
    public double calcul() {
        return dao.getValue() * 2;
    }

    // Setter conservé pour les tests JUnit (injection manuelle)
    public void setDao(IDao dao) {
        this.dao = dao;
    }
}
