package dao;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

/**
 * Implémentation développement — retourne 150.0
 * Activée avec le profil Spring "dev"
 * Résultat attendu après calcul() : 300.0
 *
 * NOTE Variante A (@Primary) :
 *   Ajouter @Primary ici pour qu'elle soit choisie par défaut
 *   quand aucun profil n'est actif et que plusieurs beans IDao coexistent.
 */
@Component("dao2")
@Profile("dev")
public class DaoImpl2 implements IDao {

    @Override
    public double getValue() {
        return 150.0;
    }
}
