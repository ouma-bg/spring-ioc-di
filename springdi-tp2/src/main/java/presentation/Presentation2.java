package presentation;

import metier.IMetier;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

/**
 * Point d'entrée principal.
 *
 * ════════════════════════════════════════════════════════════════
 *  STRATÉGIE 1 — Profils Spring (décommenter une seule ligne)
 * ════════════════════════════════════════════════════════════════
 *  "prod"  -> DaoImpl  (100.0) => Résultat = 200.0
 *  "dev"   -> DaoImpl2 (150.0) => Résultat = 300.0
 *  "file"  -> DaoFile  (180.0) => Résultat = 360.0
 *  "api"   -> DaoApi   (220.0) => Résultat = 440.0
 *
 * ════════════════════════════════════════════════════════════════
 *  STRATÉGIE 2 — @Primary (Variante A)
 * ════════════════════════════════════════════════════════════════
 *  Retirer les @Profile des classes DAO,
 *  ajouter @Primary sur celle voulue,
 *  ne pas activer de profil ici.
 *
 * ════════════════════════════════════════════════════════════════
 *  STRATÉGIE 3 — Alias @Bean (Variante B)
 * ════════════════════════════════════════════════════════════════
 *  Retirer les @Profile des classes DAO,
 *  activer DaoAliasConfig dans le @ComponentScan (déjà inclus via "config"),
 *  ne pas activer de profil ici.
 *
 * ════════════════════════════════════════════════════════════════
 *  STRATÉGIE 4 — Propriété externe (Variante C)
 * ════════════════════════════════════════════════════════════════
 *  Retirer les @Profile des classes DAO,
 *  éditer src/main/resources/app.properties (dao.target=dao|dao2|daoFile|daoApi),
 *  ne pas activer de profil ici.
 * ════════════════════════════════════════════════════════════════
 */
@Configuration
@ComponentScan(basePackages = {"dao", "metier", "config"})
public class Presentation2 {

    public static void main(String[] args) {

        AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext();

        // ── Stratégie 1 : décommenter UN seul profil ──────────────────────────
        // ctx.getEnvironment().setActiveProfiles("prod");  // -> DaoImpl  => 200.0
        // ctx.getEnvironment().setActiveProfiles("dev");   // -> DaoImpl2 => 300.0
        // ctx.getEnvironment().setActiveProfiles("file");  // -> DaoFile  => 360.0
           ctx.getEnvironment().setActiveProfiles("api");   // -> DaoApi   => 440.0
        // ──────────────────────────────────────────────────────────────────────

        ctx.register(Presentation2.class);
        ctx.refresh();

        IMetier metier = ctx.getBean(IMetier.class);
        System.out.println("Résultat = " + metier.calcul());

        ctx.close();
    }
}
