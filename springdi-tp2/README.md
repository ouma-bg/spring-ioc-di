# TP Spring IoC — Stratégies OCP (springdi-tp2)

## Structure du projet

```
springdi-tp2/
├── pom.xml
└── src/
    ├── main/
    │   ├── java/
    │   │   ├── dao/
    │   │   │   ├── IDao.java              → Interface DAO
    │   │   │   ├── DaoImpl.java           → 100.0  @Profile("prod")
    │   │   │   ├── DaoImpl2.java          → 150.0  @Profile("dev")
    │   │   │   ├── DaoFile.java           → 180.0  @Profile("file")
    │   │   │   └── DaoApi.java            → 220.0  @Profile("api")
    │   │   ├── metier/
    │   │   │   ├── IMetier.java
    │   │   │   └── MetierImpl.java        → @Autowired (JAMAIS MODIFIER)
    │   │   ├── presentation/
    │   │   │   └── Presentation2.java     → Main — activer/commenter le profil voulu
    │   │   └── config/
    │   │       ├── DaoAliasConfig.java    → Variante B (alias @Bean)
    │   │       └── PropertyDrivenConfig.java → Variante C (app.properties)
    │   └── resources/
    │       └── app.properties             → dao.target=dao|dao2|daoFile|daoApi
    └── test/
        └── java/
            └── OcpSelectionTest.java      → Tests JUnit 4
```

---

## Importer dans Eclipse

1. `File > Import > Existing Maven Projects`
2. Sélectionner le dossier `springdi-tp2`
3. Clic droit > `Maven > Update Project`

---

## Résultats attendus

| Stratégie            | Configuration                     | Résultat |
|----------------------|-----------------------------------|----------|
| Profil "prod"        | `setActiveProfiles("prod")`       | 200.0    |
| Profil "dev"         | `setActiveProfiles("dev")`        | 300.0    |
| Profil "file"        | `setActiveProfiles("file")`       | 360.0    |
| Profil "api"         | `setActiveProfiles("api")`        | 440.0    |
| @Primary (VarianteA) | Annoter une impl avec @Primary    | selon impl |
| Alias @Bean (VarianteB) | Activer DaoAliasConfig         | selon cible |
| app.properties (VarianteC) | dao.target=daoFile          | 360.0    |

---

## Stratégie 1 — Profils Spring (prêt à l'emploi)

Dans `Presentation2.java`, décommenter UNE seule ligne :
```java
ctx.getEnvironment().setActiveProfiles("prod");   // 200.0
ctx.getEnvironment().setActiveProfiles("dev");    // 300.0
ctx.getEnvironment().setActiveProfiles("file");   // 360.0
ctx.getEnvironment().setActiveProfiles("api");    // 440.0
```

---

## Variante A — @Primary

1. Retirer `@Profile` de toutes les classes DAO
2. Ajouter `@Primary` sur l'implémentation voulue (ex: DaoImpl2)
3. Lancer Presentation2 sans profil actif

---

## Variante B — Alias @Bean

1. Retirer `@Profile` de toutes les classes DAO
2. Dans `DaoAliasConfig.java` : décommenter `@Configuration`
3. Changer la cible du `@Bean` (DaoApi → DaoFile, etc.)
4. Lancer Presentation2 sans profil actif

---

## Variante C — Propriété externe

1. Retirer `@Profile` de toutes les classes DAO
2. Dans `PropertyDrivenConfig.java` : décommenter `@Configuration`
3. Éditer `app.properties` :
   ```properties
   dao.target=daoFile   # => 360.0
   ```
4. Lancer Presentation2 sans profil actif
