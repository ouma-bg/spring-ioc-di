package dao;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

/**
 * Implémentation API — retourne 220.0
 * Activée avec le profil Spring "api"
 * Résultat attendu après calcul() : 440.0
 */
@Component("daoApi")
@Profile("api")
public class DaoApi implements IDao {

    @Override
    public double getValue() {
        return 220.0;
    }
}
