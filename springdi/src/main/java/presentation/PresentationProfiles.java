package presentation;

import metier.IMetier;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = {"dao", "metier"})
public class PresentationProfiles {

    public static void main(String[] args) {
        // Création du contexte Spring avec activation du profil "dev"
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext();
        context.getEnvironment().setActiveProfiles("dev");  // Changer en "prod" pour utiliser DaoImpl
        context.register(PresentationProfiles.class);
        context.refresh();

        // Récupération du bean IMetier
        IMetier metier = context.getBean(IMetier.class);

        // Exécution et affichage du résultat
        System.out.println("Résultat (Profil dev) = " + metier.calcul());
    }
}
