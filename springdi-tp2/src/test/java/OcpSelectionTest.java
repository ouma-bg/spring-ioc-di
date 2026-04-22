import metier.IMetier;
import org.junit.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import presentation.Presentation2;

import static org.junit.Assert.assertEquals;

/**
 * Tests de non-régression OCP :
 * MetierImpl ne change jamais — seule la config change.
 */
public class OcpSelectionTest {

    // ── Tests Stratégie 1 : Profils Spring ──────────────────────────────────

    @Test
    public void prodProfile_choisitDaoImpl_200() {
        AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext();
        ctx.getEnvironment().setActiveProfiles("prod");   // DaoImpl (100.0)
        ctx.register(Presentation2.class);
        ctx.refresh();

        IMetier m = ctx.getBean(IMetier.class);
        assertEquals(200.0, m.calcul(), 1e-6);
        ctx.close();
    }

    @Test
    public void devProfile_choisitDaoImpl2_300() {
        AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext();
        ctx.getEnvironment().setActiveProfiles("dev");    // DaoImpl2 (150.0)
        ctx.register(Presentation2.class);
        ctx.refresh();

        IMetier m = ctx.getBean(IMetier.class);
        assertEquals(300.0, m.calcul(), 1e-6);
        ctx.close();
    }

    @Test
    public void fileProfile_choisitDaoFile_360() {
        AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext();
        ctx.getEnvironment().setActiveProfiles("file");   // DaoFile (180.0)
        ctx.register(Presentation2.class);
        ctx.refresh();

        IMetier m = ctx.getBean(IMetier.class);
        assertEquals(360.0, m.calcul(), 1e-6);
        ctx.close();
    }

    @Test
    public void apiProfile_choisitDaoApi_440() {
        AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext();
        ctx.getEnvironment().setActiveProfiles("api");    // DaoApi (220.0)
        ctx.register(Presentation2.class);
        ctx.refresh();

        IMetier m = ctx.getBean(IMetier.class);
        assertEquals(440.0, m.calcul(), 1e-6);
        ctx.close();
    }

    // ── Test Stratégie 4 : Propriété externe ────────────────────────────────
    // Prérequis : retirer @Profile de toutes les classes DAO
    //             et décommenter @Configuration dans PropertyDrivenConfig

    /*
    @Test
    public void propertyDaoApi_440() {
        System.setProperty("dao.target", "daoApi");  // surcharge app.properties
        AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext();
        // pas de profil actif
        ctx.register(Presentation2.class);
        ctx.refresh();

        IMetier m = ctx.getBean(IMetier.class);
        assertEquals(440.0, m.calcul(), 1e-6);
        ctx.close();
        System.clearProperty("dao.target");
    }
    */
}
