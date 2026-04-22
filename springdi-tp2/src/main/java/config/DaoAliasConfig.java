package config;

import dao.DaoApi;
import dao.IDao;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * ════════════════════════════════════════════════════
 * VARIANTE B — Alias via @Bean de configuration
 * ════════════════════════════════════════════════════
 *
 * Principe OCP :
 *   Pour changer d'implémentation, on modifie UNIQUEMENT cette classe,
 *   jamais MetierImpl ni Presentation2.
 *
 * Comment activer cette variante :
 *   1. Retirer @Profile de toutes les classes DAO
 *   2. Commenter/désactiver PropertyDrivenConfig (@Configuration retiré)
 *   3. Changer la cible ci-dessous (DaoApi → DaoFile, DaoImpl2, etc.)
 *   4. Lancer Presentation2 sans activer de profil
 *
 * Résultats selon la cible :
 *   DaoImpl  (100.0) => 200.0
 *   DaoImpl2 (150.0) => 300.0
 *   DaoFile  (180.0) => 360.0
 *   DaoApi   (220.0) => 440.0
 */
// @Configuration  // <- Décommenter pour activer cette variante
public class DaoAliasConfig {

    /**
     * Bean nommé "dao" — MetierImpl l'injectera automatiquement.
     * Changer "DaoApi target" par l'implémentation désirée.
     */
    @Bean(name = "dao")
    public IDao daoAlias(DaoApi target) {
        return target;  // alias "dao" -> "daoApi"
        // Exemples d'autres cibles :
        // return new dao.DaoImpl();
        // return new dao.DaoImpl2();
        // return new dao.DaoFile();
    }
}
