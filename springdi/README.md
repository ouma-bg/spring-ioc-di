# TP Spring IoC & DI - springdi

## Structure du projet

```
springdi/
├── pom.xml
└── src/
    ├── main/
    │   ├── java/
    │   │   ├── dao/
    │   │   │   ├── IDao.java           → Interface DAO
    │   │   │   ├── DaoImpl.java        → Implémentation 1 (retourne 100.0)
    │   │   │   └── DaoImpl2.java       → Implémentation 2 (retourne 150.0)
    │   │   ├── metier/
    │   │   │   ├── IMetier.java        → Interface Métier
    │   │   │   └── MetierImpl.java     → Implémentation Métier (@Autowired)
    │   │   └── presentation/
    │   │       ├── Presentation2.java      → Main avec config Annotations
    │   │       ├── PresentationXML.java    → Main avec config XML
    │   │       └── PresentationProfiles.java → Main avec Spring Profiles
    │   └── resources/
    │       └── applicationContext.xml  → Config XML Spring
    └── test/
        └── java/
            └── metier/
                └── MetierImplTest.java → Test unitaire JUnit
```

## Comment importer dans Eclipse

1. File > Import > Existing Maven Projects
2. Sélectionner le dossier `springdi`
3. Clic droit sur le projet > Maven > Update Project

## Exécution

### Avec annotations (@Qualifier("dao")) → Résultat = 200.0
- Lancer `Presentation2.java` comme Java Application

### Avec @Qualifier("dao2") → Résultat = 300.0
- Modifier MetierImpl.java : `@Qualifier("dao2")`
- Relancer `Presentation2.java`

### Avec XML (applicationContext.xml) → Résultat = 300.0
- Lancer `PresentationXML.java`

### Avec Spring Profiles (profil "dev") → Résultat = 300.0
- Lancer `PresentationProfiles.java`
- Changer `"dev"` en `"prod"` pour obtenir 200.0
