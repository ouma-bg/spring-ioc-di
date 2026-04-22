package config;

import dao.IDao;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.DependsOn;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.support.PropertySourcesPlaceholderConfigurer;

import java.util.Map;

/**
 * ════════════════════════════════════════════════════
 * VARIANTE C — Sélection par propriété externe
 * ════════════════════════════════════════════════════
 *
 * Principe OCP :
 *   L'implémentation IDao est choisie via app.properties (dao.target).
 *   Aucune classe Java n'est modifiée pour changer d'implémentation.
 *
 * Comment activer cette variante :
 *   1. Retirer @Profile de toutes les classes DAO
 *   2. Commenter/désactiver DaoAliasConfig
 *   3. Éditer src/main/resources/app.properties :
 *        dao.target=dao      => DaoImpl  (100.0) => Résultat 200.0
 *        dao.target=dao2     => DaoImpl2 (150.0) => Résultat 300.0
 *        dao.target=daoFile  => DaoFile  (180.0) => Résultat 360.0
 *        dao.target=daoApi   => DaoApi   (220.0) => Résultat 440.0
 *   4. Lancer Presentation2 sans activer de profil
 *
 * Note : Spring Boot ferait tout cela automatiquement via application.properties.
 *        Ici on gère manuellement le PropertySourcesPlaceholderConfigurer.
 */
// @Configuration  // <- Décommenter pour activer cette variante
@PropertySource("classpath:app.properties")
public class PropertyDrivenConfig {

    // Spring injecte automatiquement tous les beans IDao indexés par leur id
    private final Map<String, IDao> candidates;

    public PropertyDrivenConfig(Map<String, IDao> candidates) {
        this.candidates = candidates;
    }

    // Valeur lue depuis app.properties (dao par défaut si clé absente)
    @Value("${dao.target:dao}")
    private String target;

    /**
     * Crée un bean "dao" correspondant à la valeur de dao.target.
     * MetierImpl l'injectera automatiquement par nom/type.
     */
    @Bean(name = "dao")
    @DependsOn("propertySourcesPlaceholderConfigurer")
    public IDao selectedDao() {
        IDao bean = candidates.get(target);
        if (bean == null) {
            throw new IllegalArgumentException(
                "Implémentation inconnue : '" + target + "'. "
                + "Valeurs valides : dao | dao2 | daoFile | daoApi"
            );
        }
        System.out.println("[CONFIG] dao.target = " + target
            + " => " + bean.getClass().getSimpleName());
        return bean;
    }

    /**
     * Nécessaire hors Spring Boot pour résoudre les @Value avec @PropertySource.
     * Doit être static pour être traité avant l'initialisation des autres beans.
     */
    @Bean
    public static PropertySourcesPlaceholderConfigurer propertySourcesPlaceholderConfigurer() {
        return new PropertySourcesPlaceholderConfigurer();
    }
}
