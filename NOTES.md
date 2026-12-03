## TP 1

**Générer le projet**

1. J'ai pris la version 25 temurin depuis Project Structure de IntelliJ, et comme c'est le PC d'entreprise qui est en java 21, j'ai choisi d'appliquer la version 25 seulement à mon termianl que je vais utiliser pour ce projet :

```bash
    export JAVA_HOME=$HOME/.jdks/temurin-25.0.5.1
    export PATH="$JAVA_HOME/bin:$PATH"
    java -version
```
2. *Dans `pom.xml`, notez dans `NOTES.md` **chaque** dépendance déclarée (son `artifactId`, et son
   `scope` s'il y en a un), puis combien portent une balise `<version>`. D'où viennent les versions
   des autres ? Une phrase.*

- `spring-boot-starter-actuator` : 
  - Dépendance ajoutée à la main à la page de génération
  - Pas de scope
- `spring-boot-starter-webmvc` : 
  - Dépendance ajoutée à la main à la page de génération
  - Pas de scope
- `spring-boot-devtools` : 
  - Dépendance ajoutée à la main à la page de génération
  - Scope runtime : utilisé quand le projet est lancé
- `spring-boot-starter-actuator-test` : 
  - Tests pour actuator ajouté automatiquement
  - Scope test : utilisé quand on lance les tests
- `spring-boot-starter-webmvc-test` : 
  - Tests pour webmvc ajouté automatiquement
  - Scope test : utilisé quand on lance les tests

3. Premier commit, du projet tel que généré :

   ```bash
   git init -b main
   git remote add origin git@github.com:alexandrebrgn/bestioles_alexandre.git
   git add .
   git commit -m "Projet généré sur start.spring.io"
   git push --set-upstream origin main
   ```

4. **Prédiction** : *le projet généré contient déjà un test. Que vérifie-t-il ? Notez-le, puis
   lancez :*

   ```bash
   ./mvnw verify
   ```

   Le premier lancement télécharge Maven et les dépendances : quelques minutes. Collez la ligne
   `Tests run:` du résumé et la ligne `BUILD …`.

**Prédiction** : De ce que je vois il n'a l'air de rien tester, bien qu'il porte le bean `@Test`, le test `contextLoads` ne comporte rien.

`./mvnw verify` : 
```bash
[INFO] Scanning for projects...
Downloading from nexus: https://nexus-aws.lumiplan.com/repository/maven-public/org/springframework/boot/spring-boot-starter-parent/4.2.0/spring-boot-starter-parent-4.2.0.pom
[WARNING] GET request to https://nexus-aws.lumiplan.com/repository/maven-public/org/springframework/boot/spring-boot-starter-parent/4.2.0/spring-boot-starter-parent-4.2.0.pom failed (attempt 1 of 4) due to java.net.SocketException: Connection reset. Retrying immediately...
[WARNING] GET request to https://nexus-aws.lumiplan.com/repository/maven-public/org/springframework/boot/spring-boot-starter-parent/4.2.0/spring-boot-starter-parent-4.2.0.pom failed (attempt 2 of 4) due to java.net.SocketException: Connection reset. Retrying immediately...
[WARNING] GET request to https://nexus-aws.lumiplan.com/repository/maven-public/org/springframework/boot/spring-boot-starter-parent/4.2.0/spring-boot-starter-parent-4.2.0.pom failed (attempt 3 of 4) due to java.net.SocketException: Connection reset. Retrying immediately...
[ERROR] [ERROR] Some problems were encountered while processing the POMs:
[FATAL] Non-resolvable parent POM for org.sebsy:bestioles:0.0.1-SNAPSHOT: The following artifacts could not be resolved: org.springframework.boot:spring-boot-starter-parent:pom:4.2.0 (absent): Could not transfer artifact org.springframework.boot:spring-boot-starter-parent:pom:4.2.0 from/to nexus (https://nexus-aws.lumiplan.com/repository/maven-public/): Connection reset and 'parent.relativePath' points at no local POM @ line 5, column 10
 @ 
[ERROR] The build could not read 1 project -> [Help 1]
[ERROR]   
[ERROR]   The project org.sebsy:bestioles:0.0.1-SNAPSHOT (/home/homes/alexandre.b/Documents/supdevinci/java/bestioles/pom.xml) has 1 error
[ERROR]     Non-resolvable parent POM for org.sebsy:bestioles:0.0.1-SNAPSHOT: The following artifacts could not be resolved: org.springframework.boot:spring-boot-starter-parent:pom:4.2.0 (absent): Could not transfer artifact org.springframework.boot:spring-boot-starter-parent:pom:4.2.0 from/to nexus (https://nexus-aws.lumiplan.com/repository/maven-public/): Connection reset and 'parent.relativePath' points at no local POM @ line 5, column 10 -> [Help 2]
[ERROR] 
[ERROR] To see the full stack trace of the errors, re-run Maven with the -e switch.
[ERROR] Re-run Maven using the -X switch to enable full debug logging.
[ERROR] 
[ERROR] For more information about the errors and possible solutions, please read the following articles:
[ERROR] [Help 1] http://cwiki.apache.org/confluence/display/MAVEN/ProjectBuildingException
[ERROR] [Help 2] http://cwiki.apache.org/confluence/display/MAVEN/UnresolvableModelException
```

Après recherches, c'est car le PC fait passer tous les projets spring (tous nos back sont en java spring) par un nexus de l'entreprise pour lequel il me faudrait le VPN mais je ne l'ai jamais encore configuré, donc je vais contourner le problème

Du coup le test passe bien comme prévu car rien n'est testé

```bash
...
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0
...
[INFO] BUILD SUCCESS
...
```
**Lancer, puis appeler**

5. Lancez l'application :

   ```bash
    ./mvnw spring-boot:run
   ```

   *Collez la ligne `Started BestiolesApplication in …` du démarrage réussi.*
    
   ```bash
    Started BestiolesApplication in 1.049 seconds (process running for 1.246)
    ```
    
6. Dans un second terminal, appelez la sonde de santé et collez la réponse :

   ```bash
   curl localhost:8081/actuator/health
   ```

    ```bash
    {"groups":["liveness","readiness"],"status":"UP"}
    ```

**Le premier endpoint**

7. *Créez `HelloController` dans le package `org.sebsy.bestioles.web`. Il répond à `GET /hello` par
   le texte `Bonjour, <nom> !`, où `<nom>` vient du paramètre de requête `name`, facultatif, qui
   vaut `monde` quand il est absent. La classe n'a pas besoin d'être `public`.*

   Test avec curl et tout fonctionne bien

8. *Redémarrez. Pour chacun des trois appels, écrivez d'abord la réponse attendue, puis exécutez et
   collez la réponse obtenue :*

   ```bash
   curl "localhost:8081/hello?name=Lea"
   curl localhost:8081/hello
   curl "localhost:8081/hello?name="
   ```
   
    Prédictions :
   - Bonjour Lea !
   - Bonjour monde !
   - Bonjour monde !

9. remplacez `Bonjour` par `Salut`

L'application a redémarré en une fraction de seconde sans que le processus Java s'arrête : seul le contexte Spring a été rechargé, alors que la JVM tournait déjà depuis environ 22 minutes.

<details>
<summary>Rien ne se passe après la recompilation</summary>

*DevTools surveille le dossier `target/classes`. Un IDE qui compile ailleurs, ou qui ne compile qu'à
la demande, ne déclenche rien. Vérifiez que votre IDE construit le projet avec Maven, ou utilisez
`./mvnw compile`.*

</details>

10. **Prédiction** : *laissez `HelloController` où il est, et déplacez cette fois
    `BestiolesApplication` dans un package `org.sebsy.bestioles.app`. Écrivez ce que va répondre
    `curl -i localhost:8081/hello` (code HTTP compris), redémarrez, appelez, collez la ligne de
    statut et le corps. Expliquez l'écart en une phrase, puis remettez la classe à sa place et
    vérifiez que `./mvnw verify` repasse.*

    Un code 404 NOT FOUND va être provoqué.

## TP 2 

### **Un service injecté par son constructeur**

3. Clock
   - Ca va planter car mon IDE me montre cette erreur en survolant clock de mon constructeur Could not autowire. `No beans of 'Clock' type found.`
   - Réponse :
```bash
***************************
APPLICATION FAILED TO START
***************************

Description:

Parameter 1 of constructor in org.sebsy.bestioles.service.AdoptionService required a bean of type 'java.time.Clock' that could not be found.


Action:

Consider defining a bean of type 'java.time.Clock' in your configuration.
```

C'est la paramètre 1, ans mon constructeur il correspond bien au deuxième paramètre.

```java
public AdoptionService(Notifier notifier, Clock clock) {
		this.notifier = notifier;
		this.clock = clock;
	}
```
6.

**Clock** : 
```json
   "clock": {
      ...
      "dependencies": [
        "horlogeConfig"
      ],
      ...
      "type": "java.time.Clock$SystemClock"
    },
```

**AdoptionService** :
```json
  "adoptionService": {
     ...
     "dependencies": [
       "emailNotifier",
       "clock"
     ],
     ...
     "type": "org.sebsy.bestioles.service.AdoptionService"
   },
```

### **Deux `Notifier`, un seul constructeur**

7. Effectivement ça plante :
```bash
***************************
APPLICATION FAILED TO START
***************************

Description:

Parameter 0 of constructor in org.sebsy.bestioles.service.AdoptionService required a single bean, but 2 were found:
        - emailNotifier: defined in file [/home/homes/alexandre.b/Documents/supdevinci/java/bestioles/target/classes/org/sebsy/bestioles/notif/EmailNotifier.class]
        - smsNotifier: defined in file [/home/homes/alexandre.b/Documents/supdevinci/java/bestioles/target/classes/org/sebsy/bestioles/notif/SmsNotifier.class]

This may be due to missing parameter name information
```
10. L'erreur conseille une action pour régler le problème :

```bash

Action:

Consider marking one of the beans as @Primary, updating the consumer to accept multiple beans, or using @Qualifier to identify the bean that should be consumed

```

Donc j'ai juste rajouté le bean @Primary à la classe Email, maintenant ça fonctionne :

```java
    ...
    @Component
    @Primary
    class EmailNotifier implements Notifier {
    }
    ...
```

```bash
    Started BestiolesApplication in 1.046 seconds (process running for 1.224)
```

11. Prédiction : Je pense qu'il va y avoir des dépendance comme EmailNotifier. Wohoo let's go c'est eactement ça :
```json
"adoptionService": {
          ...
          "dependencies": [
            "emailNotifier",
            "clock"
          ],
         ...
        },

```

13. BUILD SUCCESS

## TP 3

1. Deux dépendances se rajoutent au pom.xml.
    Validation:
        - artifactId : `spring-boot-starter-validation`
        - scope : aucun
    Test :
        - artifactId : `spring-boot-starter-validation-test` 
        - scope : test
4. Ligne obtenue :
```bash
  >>> Refuge des Bestioles : 30 places
```
5. Je pense que ça va planter et simplement dire que la capcite-max n'est pas dans les limites du validateur `RefugesProperties` ( 1 <= x <= 50 )
Et c'est exactement ce qu'on reçoit :
```bash

***************************
APPLICATION FAILED TO START
***************************

Description:

Binding to target org.sebsy.bestioles.config.RefugeProperties failed:

    Property: bestioles.refuge.capaciteMax
    Value: "0"
    Origin: class path resource [application.yaml] - 17:19
    Reason: must be greater than or equal to 1


Action:

Update your application's configuration

```

17:19 signifie le 19ème caractère de la ligne 19 du `application.yaml` donc :

```bash

    capacite-max: {0}<=========================== CELUI LA

```

7. On ne doit pas exposer `/actuator/beans` en prod car ce sont des données de configuration, ce genre de données n'est pas censé être à disposition des utilisateurs
12.  Prédictions .jar

    | # | Lancement | Prédiction | Obtenu |
    | - | --------- | ---------- | ------ |
    | 1 | `java -jar target/bestioles-0.0.1-SNAPSHOT.jar` | Aucune idée | >>> Refuge des Bestioles : 30 places |
    | 2 | idem, `--spring.profiles.active=dev` | Ça afiichera 5 places | >>> Refuge des Bestioles : 5 places |
    | 3 | idem 2, avec la variable `BESTIOLES_REFUGE_CAPACITEMAX=12` | Ca en afficera 12 car on force les douze | >>> Refuge des Bestioles : 12 places |
    | 4 | idem 2, `--bestioles.refuge.capacite-max=7` en plus | 7 places | >>> Refuge des Bestioles : 7 places a |
    | 5 | idem 2, avec la variable à 12 **et** l'argument à 7 | erreur car capacité > variable | Ca a prit la valeur de l'argument donc : >>> Refuge (dev) : 7 places|

13.

| # | Lancement | Priorité |
        | - | --------- | ---------- |
        | 1 | `java -jar target/bestioles-0.0.1-SNAPSHOT.jar` | 5 |
        | 2 | idem, `--spring.profiles.active=dev` | 4 |
        | 3 | idem 2, avec la variable `BESTIOLES_REFUGE_CAPACITEMAX=12` | 3 |
        | 4 | idem 2, `--bestioles.refuge.capacite-max=7` en plus | 2 |
        | 5 | idem 2, avec la variable à 12 **et** l'argument à 7 | 1 |

## TP 4

### **La base, par Docker Compose et Flyway**

1.

- `pring-boot-starter-flyway` :
    - Dépendance ajoutée à la main à la page de génération
    - Pas de scope
- `spring-boot-starter-data-jpa` :
    - Dépendance ajoutée à la main à la page de génération
    - Pas de scope
- `flyway-mysql` :
    - Dépendance ajoutée à la main à la page de génération
    - Pas de scope
- `spring-boot-docker-compose` :
    - Aide pour docker
    - Scope runtime
- `mariadb-java-client` :
    - Aide pour mariaDB
    - Scope runtime
- `spring-boot-starter-data-jpa-test` :
  - Aide pour mariaDB
  - Scope test
- `spring-boot-starter-flyway-test` :
  - Aide pour mariaDB
  - Scope test

4.

Colonnes qui acceptent `NULL` : animal.color, person.age
Tables qui n'auront pas d'identité : les deux tables pivots (person_animals, person_role)

5.

Prédiction : Non, étant donné qu'on a pas encore créé de base puis connecté (docker) je pense qu'il va dire qu'il manque de la config
Okay j'avais mal compris, après avoir relu, à l'aide de compose.yaml, la base docker est créé au moment du lancement, puis a rajouté les migrations V1 et V2 et téléchargeant tout ce qui était nécessaire

**Started** : 

```bash
Started BestiolesApplication in 30.312 seconds (process running for 30.516)
```

**DockerCli** :

```bash
2026-12-03T12:37:06.633+01:00  INFO 51045 --- [bestioles] [utReader-stderr] o.s.boot.docker.compose.core.DockerCli   :  mariadb Pulled 
2026-12-03T12:37:06.658+01:00  INFO 51045 --- [bestioles] [utReader-stderr] o.s.boot.docker.compose.core.DockerCli   :  Network bestioles_default  Creating
2026-12-03T12:37:06.686+01:00  INFO 51045 --- [bestioles] [utReader-stderr] o.s.boot.docker.compose.core.DockerCli   :  Network bestioles_default  Created
2026-12-03T12:37:06.686+01:00  INFO 51045 --- [bestioles] [utReader-stderr] o.s.boot.docker.compose.core.DockerCli   :  Container bestioles-mariadb-1  Creating
2026-12-03T12:37:06.833+01:00  INFO 51045 --- [bestioles] [utReader-stderr] o.s.boot.docker.compose.core.DockerCli   :  Container bestioles-mariadb-1  Created
2026-12-03T12:37:06.841+01:00  INFO 51045 --- [bestioles] [utReader-stderr] o.s.boot.docker.compose.core.DockerCli   :  Container bestioles-mariadb-1  Starting
2026-12-03T12:37:06.966+01:00  INFO 51045 --- [bestioles] [utReader-stderr] o.s.boot.docker.compose.core.DockerCli   :  Container bestioles-mariadb-1  Started
2026-12-03T12:37:06.966+01:00  INFO 51045 --- [bestioles] [utReader-stderr] o.s.boot.docker.compose.core.DockerCli   :  Container bestioles-mariadb-1  Waiting
2026-12-03T12:37:07.466+01:00  INFO 51045 --- [bestioles] [utReader-stderr] o.s.boot.docker.compose.core.DockerCli   :  Container bestioles-mariadb-1  Healthy
```

+ beaucoup de logs sur l'avancée des téléchargements

**Flyway** : 

```bash
2026-12-03T12:37:13.503+01:00  INFO 51045 --- [bestioles] [  restartedMain] o.f.c.i.s.JdbcTableSchemaHistory         : Schema history table `bestioles`.`flyway_schema_history` does not exist yet
2026-12-03T12:37:13.504+01:00  INFO 51045 --- [bestioles] [  restartedMain] o.f.core.internal.command.DbValidate     : Successfully validated 2 migrations (execution time 00:00.008s)
2026-12-03T12:37:13.510+01:00  INFO 51045 --- [bestioles] [  restartedMain] o.f.c.i.s.JdbcTableSchemaHistory         : Creating Schema History table `bestioles`.`flyway_schema_history` ...
2026-12-03T12:37:13.545+01:00  INFO 51045 --- [bestioles] [  restartedMain] o.f.core.internal.command.DbMigrate      : Current version of schema `bestioles`: << Empty Schema >>
2026-12-03T12:37:13.551+01:00  INFO 51045 --- [bestioles] [  restartedMain] o.f.core.internal.command.DbMigrate      : Migrating schema `bestioles` to version "1 - schema"
2026-12-03T12:37:13.604+01:00  INFO 51045 --- [bestioles] [  restartedMain] o.f.core.internal.command.DbMigrate      : Migrating schema `bestioles` to version "2 - donnees"
2026-12-03T12:37:13.616+01:00  INFO 51045 --- [bestioles] [  restartedMain] o.f.core.internal.command.DbMigrate      : Successfully applied 2 migrations to schema `bestioles`, now at version v2 (execution time 00:00.041s)
```

### **Des entités qui épousent les tables**