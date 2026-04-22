package dao;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

/**
 * Implémentation fichier — retourne 180.0
 * Activée avec le profil Spring "file"
 * Résultat attendu après calcul() : 360.0
 */
@Component("daoFile")
@Profile("file")
public class DaoFile implements IDao {

    @Override
    public double getValue() {
        return 180.0;
    }
}
