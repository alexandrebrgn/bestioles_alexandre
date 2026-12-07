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

___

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

___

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

___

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

6. Entités

Pas de logs car étonnement ça buildais du premier coup, j'ai récupéré Person Species et Animal depuis le diaporama dont je me suis inspiré pour les autres schémas

```bash
2026-12-03T14:32:16.175+01:00  INFO 61368 --- [bestioles] [  restartedMain] o.sebsy.bestioles.BestiolesApplication   : Starting BestiolesApplication using Java 25.0.5.1 with PID 61368 (/home/homes/alexandre.b/Documents/supdevinci/java/bestioles/target/classes started by alexandre.b in /home/homes/alexandre.b/Documents/supdevinci/java/bestioles)
2026-12-03T14:32:16.178+01:00  INFO 61368 --- [bestioles] [  restartedMain] o.sebsy.bestioles.BestiolesApplication   : No active profile set, falling back to 1 default profile: "default"
2026-12-03T14:32:16.230+01:00  INFO 61368 --- [bestioles] [  restartedMain] .e.DevToolsPropertyDefaultsPostProcessor : Devtools property defaults active! Set 'spring.devtools.add-properties' to 'false' to disable
2026-12-03T14:32:16.231+01:00  INFO 61368 --- [bestioles] [  restartedMain] .e.DevToolsPropertyDefaultsPostProcessor : For additional web related logging consider setting the 'logging.level.web' property to 'DEBUG'
2026-12-03T14:32:16.248+01:00  INFO 61368 --- [bestioles] [  restartedMain] .s.b.d.c.l.DockerComposeLifecycleManager : Using Docker Compose file /home/homes/alexandre.b/Documents/supdevinci/java/bestioles/compose.yaml
2026-12-03T14:32:17.038+01:00  INFO 61368 --- [bestioles] [utReader-stderr] o.s.boot.docker.compose.core.DockerCli   :  Container bestioles-mariadb-1  Starting
2026-12-03T14:32:17.335+01:00  INFO 61368 --- [bestioles] [utReader-stderr] o.s.boot.docker.compose.core.DockerCli   :  Container bestioles-mariadb-1  Started
2026-12-03T14:32:17.335+01:00  INFO 61368 --- [bestioles] [utReader-stderr] o.s.boot.docker.compose.core.DockerCli   :  Container bestioles-mariadb-1  Waiting
2026-12-03T14:32:17.837+01:00  INFO 61368 --- [bestioles] [utReader-stderr] o.s.boot.docker.compose.core.DockerCli   :  Container bestioles-mariadb-1  Healthy
2026-12-03T14:32:20.811+01:00  INFO 61368 --- [bestioles] [  restartedMain] .s.d.r.c.RepositoryConfigurationDelegate : Bootstrapping Spring Data JPA repositories in DEFAULT mode.
2026-12-03T14:32:20.838+01:00  INFO 61368 --- [bestioles] [  restartedMain] .s.d.r.c.RepositoryConfigurationDelegate : Finished Spring Data repository scanning in 15 ms. Found 0 JPA repository interfaces.
2026-12-03T14:32:21.353+01:00  INFO 61368 --- [bestioles] [  restartedMain] o.s.boot.tomcat.TomcatWebServer          : Tomcat initialized with port 8081 (http)
2026-12-03T14:32:21.366+01:00  INFO 61368 --- [bestioles] [  restartedMain] o.apache.catalina.core.StandardService   : Starting service [Tomcat]
2026-12-03T14:32:21.366+01:00  INFO 61368 --- [bestioles] [  restartedMain] o.apache.catalina.core.StandardEngine    : Starting Servlet engine: [Apache Tomcat/11.0.27]
2026-12-03T14:32:21.397+01:00  INFO 61368 --- [bestioles] [  restartedMain] b.w.c.s.WebApplicationContextInitializer : Root WebApplicationContext: initialization completed in 1344 ms
2026-12-03T14:32:21.712+01:00  INFO 61368 --- [bestioles] [  restartedMain] org.flywaydb.core.FlywayExecutor         : Database: jdbc:mariadb://127.0.0.1:32769/bestioles?user=bestioles&password=******** (MariaDB 12.3)
2026-12-03T14:32:21.788+01:00  INFO 61368 --- [bestioles] [  restartedMain] o.f.core.internal.command.DbValidate     : Successfully validated 2 migrations (execution time 00:00.031s)
2026-12-03T14:32:21.810+01:00  INFO 61368 --- [bestioles] [  restartedMain] o.f.core.internal.command.DbMigrate      : Current version of schema `bestioles`: 2
2026-12-03T14:32:21.816+01:00  INFO 61368 --- [bestioles] [  restartedMain] o.f.core.internal.command.DbMigrate      : Schema `bestioles` is up to date. No migration necessary.
2026-12-03T14:32:21.921+01:00  INFO 61368 --- [bestioles] [  restartedMain] org.hibernate.orm.jpa                    : HHH008540: Processing PersistenceUnitInfo [name: default]
2026-12-03T14:32:21.961+01:00  INFO 61368 --- [bestioles] [  restartedMain] org.hibernate.orm.core                   : HHH000001: Hibernate ORM core version 7.4.15.Final
2026-12-03T14:32:22.290+01:00  INFO 61368 --- [bestioles] [  restartedMain] o.s.o.j.p.SpringPersistenceUnitInfo      : No LoadTimeWeaver setup: ignoring JPA class transformer
2026-12-03T14:32:22.317+01:00  INFO 61368 --- [bestioles] [  restartedMain] com.zaxxer.hikari.HikariDataSource       : HikariPool-1 - Starting...
2026-12-03T14:32:22.328+01:00  INFO 61368 --- [bestioles] [  restartedMain] com.zaxxer.hikari.pool.HikariPool        : HikariPool-1 - Added connection org.mariadb.jdbc.Connection@2f3624c9
2026-12-03T14:32:22.330+01:00  INFO 61368 --- [bestioles] [  restartedMain] com.zaxxer.hikari.HikariDataSource       : HikariPool-1 - Start completed.
2026-12-03T14:32:22.394+01:00  INFO 61368 --- [bestioles] [  restartedMain] org.hibernate.orm.connections.pooling    : HHH10001005: Database info:
        Database JDBC URL [jdbc:mariadb://127.0.0.1:32769/bestioles]
        Database driver: MariaDB Connector/J
        Database dialect: MariaDBDialect
        Database version: 12.3.4
        Default catalog/schema: bestioles/undefined
        Autocommit mode: undefined/unknown
        Isolation level: REPEATABLE_READ [default REPEATABLE_READ]
        JDBC fetch size: none
        Pool: DataSourceConnectionProvider
        Minimum pool size: undefined/unknown
        Maximum pool size: undefined/unknown
2026-12-03T14:32:23.192+01:00  INFO 61368 --- [bestioles] [  restartedMain] org.hibernate.orm.core                   : HHH000489: No JTA platform available (set 'hibernate.transaction.jta.platform' to enable JTA platform integration)
2026-12-03T14:32:23.225+01:00  INFO 61368 --- [bestioles] [  restartedMain] j.LocalContainerEntityManagerFactoryBean : Initialized JPA EntityManagerFactory for persistence unit 'default'
2026-12-03T14:32:23.699+01:00  INFO 61368 --- [bestioles] [  restartedMain] o.s.b.a.e.web.EndpointLinksResolver      : Exposing 1 endpoint beneath base path '/actuator'
2026-12-03T14:32:23.758+01:00  INFO 61368 --- [bestioles] [  restartedMain] o.s.boot.tomcat.TomcatWebServer          : Tomcat started on port 8081 (http) with context path '/'
2026-12-03T14:32:23.765+01:00  INFO 61368 --- [bestioles] [  restartedMain] o.sebsy.bestioles.BestiolesApplication   : Started BestiolesApplication in 8.049 seconds (process running for 8.446)
```

7.

Je rencontre don cun problème

```bash
***************************
APPLICATION FAILED TO START
***************************

Description:

Failed to configure a DataSource: 'url' attribute is not specified and no embedded datasource could be configured.

Reason: Failed to determine a suitable driver class


Action:

Consider the following:
        If you want an embedded database (H2, HSQL or Derby), please put it on the classpath.
        If you have database settings to be loaded from a particular profile you may need to activate it (no profiles are currently active).

```

Pour moi c'est évident, étant donné qu'il utilise le mot configure (Failed to configure), ça va frocément se trouver dans application.yaml, avec surement un clé url manquante
Je me suis aidé de claude pour trouver une solution catr aucune ne me venait à l'esprit donc il m'a conseillé ça :

```yaml
spring:
  ...
  docker:
  compose:
    skip:[enonce.md](../enonce.md)
      in-tests: false
  ...
```

Cela permet de ne pas démarrer docker compose pendant les tests, en le passant à false on dit à Spring de démarerr quand même mariaDB pendant les tests.
Le test est même plus utile qu'avant : il vérifie maintenant pour de vrai que l'appli démarre sur la base.

Avec la commande `mvn spring-boot:run`, l'application aurait démarré et flyway aurait appliqué les migrations

### **Faire refuser `validate`**

8.

```java
    @Column(name = "couleur")
    private String color;
```
Je pense que puisque ça en correspondra pas au schema migration qui attends un `color` ça va faire du sale, un peu comme l'exemple du cours qui mappe commonName en common_name pour respecter les bonne pratique de convention de nommage, et pour correspondre à la casse du schema de migration.

```bash
org.springframework.beans.factory.BeanCreationException: Error creating bean with name 'entityManagerFactory' defined in class path resource [org/springframework/boot/hibernate/autoconfigure/HibernateJpaConfiguration.class]: Unable to build Hibernate SessionFactory  [persistence unit: default] ; nested exception is org.hibernate.tool.schema.spi.SchemaManagementException: Schema validation: missing column [couleur] in table [animal]
```

___

## TP 5 

**Les repositories et le banc d'essai**

2.

```bash
./mvnw spring-boot:run -Dspring-boot.run.profiles=requetes -Dspring-boot.run.arguments=--server.port=8081
```

```text
2026-12-04T12:09:26.783+01:00  INFO 36618 --- [bestioles] [  restartedMain] o.sebsy.bestioles.BestiolesApplication   : The following 1 profile is active: "requetes"
2026-12-04T12:09:31.566+01:00  INFO 36618 --- [bestioles] [  restartedMain] o.sebsy.bestioles.BestiolesApplication   : Started BestiolesApplication in 5.017 seconds (process running for 5.266)
>>> Refuge des Bestioles : 12 places
Hibernate: select s1_0.id,s1_0.common_name,s1_0.latin_name from species s1_0 where s1_0.common_name=? limit ?
>>> findFirstByCommonName(Chat) = Optional[Species[1, Chat]]
Hibernate: select s1_0.id,s1_0.common_name,s1_0.latin_name from species s1_0 where upper(s1_0.latin_name) like upper(?) escape '\\'
>>> findByLatinNameContainingIgnoreCase(LUPUS) = [Species[2, Chien]]
Hibernate: select p1_0.id,p1_0.active,p1_0.age,p1_0.firstname,p1_0.lastname,p1_0.login,p1_0.mdp from person p1_0 where p1_0.lastname=? or p1_0.firstname=?
>>> findByLastnameOrFirstname(Martin, Karim) = [Person{id=2, firstname='Lea', lastname='Martin'}, Person{id=3, firstname='Karim', lastname='Benali'}]
Hibernate: select p1_0.id,p1_0.active,p1_0.age,p1_0.firstname,p1_0.lastname,p1_0.login,p1_0.mdp from person p1_0 where p1_0.age>=?
>>> findByAgeGreaterThanEqual(30) = [Person{id=1, firstname='Henri', lastname='Lamarque'}, Person{id=3, firstname='Karim', lastname='Benali'}]
Hibernate: select p1_0.id,p1_0.active,p1_0.age,p1_0.firstname,p1_0.lastname,p1_0.login,p1_0.mdp from person p1_0 where p1_0.active=true
>>> findByActiveTrue() = [Person{id=1, firstname='Henri', lastname='Lamarque'}, Person{id=2, firstname='Lea', lastname='Martin'}, Person{id=3, firstname='Karim', lastname='Benali'}, Person{id=4, firstname='Sofia', lastname='Rossi'}]
Hibernate: select a1_0.id,a1_0.color,a1_0.name,a1_0.sex,a1_0.species_id from animal a1_0 where a1_0.species_id=?
>>> findBySpecies(Chat) = [Animal[2, Mia], Animal[4, Nala], Animal[7, Tigrou]]
Hibernate: select a1_0.id,a1_0.color,a1_0.name,a1_0.sex,a1_0.species_id from animal a1_0 join species s1_0 on s1_0.id=a1_0.species_id where s1_0.common_name=?
>>> findBySpeciesCommonName(Lapin) = [Animal[3, Caramel], Animal[6, Pomme]]
Hibernate: select a1_0.id,a1_0.color,a1_0.name,a1_0.sex,a1_0.species_id from animal a1_0 where a1_0.color in (?,?)
>>> findByColorIn([Roux, Gris]) = [Animal[3, Caramel], Animal[6, Pomme]]
Hibernate: select count(a1_0.id) from animal a1_0 where a1_0.sex=?
>>> countBySex(F) = 3
```

**Des requêtes dérivées**

3.

```java
// SpeciesRepository
Optional<Species> findFirstByCommonName(String commonName);
List<Species> findByLatinNameContainingIgnoreCase(String fragment);

// PersonRepository
List<Person> findByLastnameOrFirstname(String lastname, String firstname);
List<Person> findByAgeGreaterThanEqual(Integer age);
List<Person> findByActiveTrue();

// AnimalRepository
List<Animal> findBySpecies(Species species);
List<Animal> findBySpeciesCommonName(String commonName);
List<Animal> findByColorIn(Collection<String> colors);
long countBySex(Sex sex);
```

| # | Méthode et arguments | Résultat affiché | SQL relevé dans le journal |
| - | -------------------- | ---------------- | -------------------------- |
| 1 | `speciesRepository.findFirstByCommonName("Chat")` | `Optional[Species[1, Chat]]` | `select s1_0.id,s1_0.common_name,s1_0.latin_name from species s1_0 where s1_0.common_name=? limit ?` |
| 2 | `speciesRepository.findByLatinNameContainingIgnoreCase("LUPUS")` | `[Species[2, Chien]]` | `select s1_0.id,s1_0.common_name,s1_0.latin_name from species s1_0 where upper(s1_0.latin_name) like upper(?) escape '\\'` |
| 3 | `personRepository.findByLastnameOrFirstname("Martin", "Karim")` | `[Person{id=2, firstname='Lea', lastname='Martin'}, Person{id=3, firstname='Karim', lastname='Benali'}]` | `select p1_0.id,p1_0.active,p1_0.age,p1_0.firstname,p1_0.lastname,p1_0.login,p1_0.mdp from person p1_0 where p1_0.lastname=? or p1_0.firstname=?` |
| 4 | `personRepository.findByAgeGreaterThanEqual(30)` | `[Person{id=1, firstname='Henri', lastname='Lamarque'}, Person{id=3, firstname='Karim', lastname='Benali'}]` | `select p1_0.id,p1_0.active,p1_0.age,p1_0.firstname,p1_0.lastname,p1_0.login,p1_0.mdp from person p1_0 where p1_0.age>=?` |
| 5 | `personRepository.findByActiveTrue()` | `[Person{id=1, firstname='Henri', lastname='Lamarque'}, Person{id=2, firstname='Lea', lastname='Martin'}, Person{id=3, firstname='Karim', lastname='Benali'}, Person{id=4, firstname='Sofia', lastname='Rossi'}]` | `select p1_0.id,p1_0.active,p1_0.age,p1_0.firstname,p1_0.lastname,p1_0.login,p1_0.mdp from person p1_0 where p1_0.active=true` |
| 6 | `animalRepository.findBySpecies(chat)` (l'espèce `Chat` lue en base) | `[Animal[2, Mia], Animal[4, Nala], Animal[7, Tigrou]]` | `select a1_0.id,a1_0.color,a1_0.name,a1_0.sex,a1_0.species_id from animal a1_0 where a1_0.species_id=?` |
| 7 | `animalRepository.findBySpeciesCommonName("Lapin")` | `[Animal[3, Caramel], Animal[6, Pomme]]` | `select a1_0.id,a1_0.color,a1_0.name,a1_0.sex,a1_0.species_id from animal a1_0 join species s1_0 on s1_0.id=a1_0.species_id where s1_0.common_name=?` |
| 8 | `animalRepository.findByColorIn(List.of("Roux", "Gris"))` | `[Animal[3, Caramel], Animal[6, Pomme]]` | `select a1_0.id,a1_0.color,a1_0.name,a1_0.sex,a1_0.species_id from animal a1_0 where a1_0.color in (?,?)` |
| 9 | `animalRepository.countBySex(Sex.F)` | `3` | `select count(a1_0.id) from animal a1_0 where a1_0.sex=?` |
| 10 | `speciesRepository.findAllSortedByCommonName()` | `[Species[1, Chat], Species[2, Chien], Species[3, Lapin]]` | `select s1_0.id,s1_0.common_name,s1_0.latin_name from species s1_0 order by s1_0.common_name` |
| 11 | `speciesRepository.findByCommonNamePattern("C%")` | `[Species[1, Chat], Species[2, Chien]]` | `select s1_0.id,s1_0.common_name,s1_0.latin_name from species s1_0 where s1_0.common_name like replace(?,'\\','\\\\')` |
| 12 | `personRepository.findByAgeBetweenSorted(25, 40)` | `[Person{id=4, firstname='Sofia', lastname='Rossi'}, Person{id=3, firstname='Karim', lastname='Benali'}]` | `select p1_0.id,p1_0.active,p1_0.age,p1_0.firstname,p1_0.lastname,p1_0.login,p1_0.mdp from person p1_0 where p1_0.age between ? and ? order by p1_0.age` |
| 13 | `animalRepository.findByNamePrefixNative("Ca")` | `[Animal[3, Caramel]]` | `select * from animal where name like concat(?, '%')` |

4.

**Prédiction** : pour `findBySpecies(chat)`, je m'attends à **aucune jointure** sur `species` :

```sql
select a.id, a.color, a.name, a.sex, a.species_id from animal a where a.species_id = ?
```

La clé étrangère `species_id` est déjà dans la table `animal`, et l'objet `Species` passé en argument a déjà son identifiant (1). Hibernate n'a qu'à comparer `species_id` à cet identifiant. À l'inverse, `findBySpeciesCommonName("Lapin")` a besoin de `common_name`, qui n'existe que dans `species` : là, il faut une jointure.

**Vérification** dans le journal :

```bash
Hibernate: select a1_0.id,a1_0.color,a1_0.name,a1_0.sex,a1_0.species_id from animal a1_0 where a1_0.species_id=?
>>> findBySpecies(Chat) = [Animal[2, Mia], Animal[4, Nala], Animal[7, Tigrou]]
Hibernate: select a1_0.id,a1_0.color,a1_0.name,a1_0.sex,a1_0.species_id from animal a1_0 join species s1_0 on s1_0.id=a1_0.species_id where s1_0.common_name=?
>>> findBySpeciesCommonName(Lapin) = [Animal[3, Caramel], Animal[6, Pomme]]
```

Prédiction confirmée : pas de jointure quand on passe l'objet `Species` (filtre direct sur `species_id`), une jointure quand on passe le nom commun.

**Les `%` de `Containing`** : la clause relevée dans le journal est

```bash
where upper(s1_0.latin_name) like upper(?) escape '\\'
```

Les `%` n'apparaissent pas dans le SQL parce que la requête est préparée : le texte SQL ne contient que des `?`, et les valeurs sont envoyées à part, au moment de l'exécution. C'est Spring Data qui ajoute les `%` **autour de la valeur** avant de la lier au `?`, et non dans le texte de la requête. En relançant avec `--logging.level.org.hibernate.orm.jdbc.bind=TRACE`, on voit la valeur réellement liée :

```bash
Hibernate: select s1_0.id,s1_0.common_name,s1_0.latin_name from species s1_0 where upper(s1_0.latin_name) like upper(?) escape '\\'
2026-12-04T12:19:05.188+01:00 TRACE 38857 --- [bestioles] [  restartedMain] org.hibernate.orm.jdbc.bind              : binding parameter (1:VARCHAR) <- [%LUPUS%]
```

Le `escape '\\'` sert à la même logique : si l'argument contenait lui-même un `%` ou un `_`, Spring Data le précéderait d'un `\` pour qu'il soit cherché littéralement, et non comme joker.

**Passer à `@Query`**

5.

```java
// SpeciesRepository
@Query("select s from Species s order by s.commonName")
List<Species> findAllSortedByCommonName();

@Query("select s from Species s where s.commonName like :pattern")
List<Species> findByCommonNamePattern(String pattern);

// PersonRepository
@Query("select p from Person p where p.age between :min and :max order by p.age")
List<Person> findByAgeBetweenSorted(Integer min, Integer max);
```

Résultats et SQL : lignes 10 à 12 du tableau.

**Du SQL natif, et quand l'erreur arrive**

6.

```java
// AnimalRepository
@Query(value = "select * from animal where name like concat(:prefix, '%')", nativeQuery = true)
List<Animal> findByNamePrefixNative(String prefix);
```

Résultat et SQL : ligne 13 du tableau. Le SQL relevé est exactement le texte écrit dans `@Query`, `:prefix` remplacé par `?` : Hibernate ne le traduit pas, il l'envoie tel quel à MariaDB.

7.

**Prédiction** :
- faute de nom de champ dans une `@Query` JPQL (`p.nom` au lieu de `p.age` dans `findByAgeBetweenSorted`) : l'application **ne démarre pas**. Spring Data fait analyser chaque `@Query` JPQL par Hibernate dès la création du repository, au démarrage, et Hibernate voit que `Person` n'a pas de champ `nom`.
- faute de nom de colonne dans la requête native (`nom` au lieu de `name`) : l'application **démarre** (ligne `Started`) ; l'erreur n'arrive qu'à l'**exécution** de la requête, dans `DemoRequetes`, et c'est MariaDB qui la signale.

**Vérification** (dans une copie de travail du projet, lancée avec le profil `requetes`) :

Faute JPQL : pas de ligne `Started`, l'échec a lieu à la création du bean `personRepository`. Dernière ligne `Caused by:` :

```text
Caused by: org.hibernate.query.sqm.PathElementException: Could not resolve attribute 'nom' of 'org.sebsy.bestioles.model.Person'
```

Faute native : l'application démarre, puis échoue à l'exécution de la requête :

```text
2026-12-04T14:21:28.742+01:00  INFO 55577 --- [bestioles] [  restartedMain] o.sebsy.bestioles.BestiolesApplication   : Started BestiolesApplication in 16.176 seconds (process running for 16.554)
...
Hibernate: select * from animal where nom like concat(?, '%')
2026-12-04T14:21:29.113+01:00  WARN 55577 --- [bestioles] [  restartedMain] org.hibernate.orm.jdbc.error             : HHH000247: ErrorCode: 1054, SQLState: 42S22
2026-12-04T14:21:29.113+01:00  WARN 55577 --- [bestioles] [  restartedMain] org.hibernate.orm.jdbc.error             : (conn=5) Unknown column 'nom' in 'WHERE'
```

Dernière ligne `Caused by:` :

```text
Caused by: java.sql.SQLSyntaxErrorException: (conn=5) Unknown column 'nom' in 'WHERE'
```

Les deux prédictions sont confirmées.

**Explication** : le JPQL parle des entités, que Hibernate connaît par leur métamodèle (les classes `@Entity` et leurs champs) dès le démarrage ; il peut donc analyser la requête et vérifier `p.nom` sans rien demander à la base, et Spring Data le fait au moment de créer le repository. Le SQL natif, lui, est transmis tel quel à MariaDB sans être analysé : ni Spring ni Hibernate ne savent quelles colonnes existent dans `animal`, seule la base le sait, et elle ne le dit qu'au moment où elle reçoit et exécute la requête.

Les requêtes du projet sont restées justes : les fautes n'ont été faites que dans la copie de travail, supprimée ensuite.

___

## TP 06

**Paginer et compter**

```java
// PersonRepository (étape 1)
Page<Person> findByAgeLessThan(Integer age, Pageable pageable);

// AnimalRepository (étape 4)
Slice<Animal> findBySpeciesCommonName(String commonName, Pageable pageable);
```

**Prédictions**

- Étape 1 : **2 requêtes**, le `select` de la page puis un `count` : la page est pleine (2 personnes sur les 3 de moins de 40 ans), Spring ne peut pas connaître le total sans compter. Contenu attendu : Karim, Lea ; 2 pages, 3 éléments.
- Étape 2 : **1 requête** : les 4 personnes tiennent dans la page 0 de 10 ; la page n'est pas pleine, Spring en déduit le total sans `count`.
- Étape 3 : contenu attendu **Nala, Oscar** (par nom : Caramel, Mia | Nala, Oscar | Pomme, Rex | Tigrou) ; 4 pages, 7 éléments ; **2 requêtes** (page pleine, donc `count`). Forme du `limit` attendue : `limit ?,?` (décalage puis taille, syntaxe MariaDB/MySQL).
- Étape 4 : **1 requête**, pas de `count` avec un `Slice` ; contenu attendu Mia, Nala ; `hasNext() = true` (il reste Tigrou).

| # | Appel | Requêtes prédites | Requêtes relevées | Résultat |
| - | ----- | ----------------- | ----------------- | -------- |
| 1 | `personRepository.findByAgeLessThan(40, PageRequest.of(0, 2, Sort.by("firstname")))` | 2 | 2 : `select p1_0.id,p1_0.active,p1_0.age,p1_0.firstname,p1_0.lastname,p1_0.login,p1_0.mdp from person p1_0 where p1_0.age<? order by p1_0.firstname limit ?`<br>`select count(p1_0.id) from person p1_0 where p1_0.age<?` | `contenu = [Person{id=3, firstname='Karim', lastname='Benali'}, Person{id=2, firstname='Lea', lastname='Martin'}], pages = 2, éléments = 3` |
| 2 | `personRepository.findByAgeLessThan(60, PageRequest.of(0, 10))` | 1 | 1 : `select p1_0.id,p1_0.active,p1_0.age,p1_0.firstname,p1_0.lastname,p1_0.login,p1_0.mdp from person p1_0 where p1_0.age<? limit ?` | `contenu = [Person{id=1, firstname='Henri', lastname='Lamarque'}, Person{id=2, firstname='Lea', lastname='Martin'}, Person{id=3, firstname='Karim', lastname='Benali'}, Person{id=4, firstname='Sofia', lastname='Rossi'}], pages = 1, éléments = 4` |
| 3 | `animalRepository.findAll(PageRequest.of(1, 2, Sort.by("name")))` | 2 | 2 : `select a1_0.id,a1_0.color,a1_0.name,a1_0.sex,a1_0.species_id from animal a1_0 order by a1_0.name limit ?,?`<br>`select count(a1_0.id) from animal a1_0` | `contenu = [Animal[4, Nala], Animal[5, Oscar]], pages = 4, éléments = 7` |
| 4 | `animalRepository.findBySpeciesCommonName("Chat", PageRequest.of(0, 2))` | 1 | 1 : `select a1_0.id,a1_0.color,a1_0.name,a1_0.sex,a1_0.species_id from animal a1_0 join species s1_0 on s1_0.id=a1_0.species_id where s1_0.common_name=? limit ?` | `contenu = [Animal[2, Mia], Animal[4, Nala]], hasNext = true` |

## TP 08

### **Zéro contrôleur**

2. **Predictions** : Chaque repository sera exposé, et /persons/3 sera un READ de la personne numéro 3. Parmis les champs de `Person` il ne devrait pas y avoir de diffusé : login, mdp.
### **Les réglages globaux**

3. Dans `application.yaml`, sous `spring.data.rest` : `base-path: /api`, `default-page-size: 5`, `max-page-size: 50`, `return-body-on-create: true`.

## TP 09

### **Le contrôleur, et le sort de Data REST**

4. **Prédiction** : l'application démarre (le contrôleur et Data REST ne passent pas par le même handler mapping, et celui du contrôleur est consulté en premier). `/api/animaux/1` → contrôleur, 200 `AnimalDto` ; `?page=0&size=2` → contrôleur, 200, les 7 animaux (il ignore `page` et `size`) ; `/api/animaux/search` → contrôleur, 400 (`search` n'est pas un `Integer`) ; `/api` → Data REST, 200, les `_links` ; `PATCH /api/persons/3` → Data REST, 200, login changé en `pirate`.

```
$ curl localhost:8081/api/animaux/1
HTTP/1.1 200   Content-Type: application/json
{"id":1,"name":"Rex","sex":"M","color":"Fauve","espece":"Chien"}

$ curl "localhost:8081/api/animaux?page=0&size=2"
HTTP/1.1 200   Content-Type: application/json
[{"id":3,"name":"Caramel","sex":"M","color":"Roux","espece":"Lapin"},{"id":2,"name":"Mia","sex":"F","color":"Noir","espece":"Chat"},{"id":4,"name":"Nala", …   (les 7 animaux)

$ curl localhost:8081/api/animaux/search
HTTP/1.1 400   Content-Type: application/json
{"timestamp":"2026-12-07T09:24:28.177Z","status":400,"error":"Bad Request","trace":"org.springframework.web.method.annotation.MethodArgumentTypeMismatchException: Method parameter 'id': Failed to convert value of type 'java.lang.String' to required type 'java.lang.Integer'; For input string: \"search\" …

$ curl localhost:8081/api
HTTP/1.1 200   Content-Type: application/vnd.hal+json
{ "_links" : { "animaux" : { "href" : "http://localhost:8081/api/animaux{?page,size,sort*}", … "persons" …, "species" …, "roles" …, "profile" … } }

$ curl -i -X PATCH localhost:8081/api/persons/3 -H 'Content-Type: application/json' -d '{"login":"pirate"}'
HTTP/1.1 200   Content-Type: application/vnd.hal+json
{ "_links" : { "self" : { "href" : "http://localhost:8081/api/persons/3" }, … }, "active" : true, "age" : 35, "firstname" : "Karim", "lastname" : "Benali", "login" : "pirate" }
```

- **Requête qui a écrit** : le `PATCH /api/persons/3` (login de Karim devenu `pirate` en base), et c'est **Data REST** qui a répondu (`application/vnd.hal+json`) ; les trois `/api/animaux…` ont été servies par `AnimalController` (`application/json`).
- **Écart** : aucun, la prédiction était juste.

5. **Prédiction** : avec `annotated`, seuls les repositories annotés `@RepositoryRestResource` sont exportés, donc seul `AnimalRepository` reste. `/api` → 200, `_links` réduits à `animaux` et `profile` ; `/api/persons/2` → 404 ; `/api/profile` → 200, un seul profil, `animaux`.

```
$ curl localhost:8081/api
HTTP/1.1 200   Content-Type: application/vnd.hal+json
{ "_links" : { "animaux" : { "href" : "http://localhost:8081/api/animaux{?page,size,sort*}", "templated" : true }, "profile" : { "href" : "http://localhost:8081/api/profile" } } }

$ curl localhost:8081/api/persons/2
HTTP/1.1 404   Content-Type: application/json
{"timestamp":"2026-12-07T09:47:23.534Z","status":404,"error":"Not Found","trace":"org.springframework.web.servlet.resource.NoResourceFoundException: No static resource api/persons/2 for request '/api/persons/2'. …","message":"No static resource api/persons/2.","path":"/api/persons/2"}

$ curl localhost:8081/api/profile
HTTP/1.1 200   Content-Type: application/vnd.hal+json
{ "_links" : { "self" : { "href" : "http://localhost:8081/api/profile" }, "animaux" : { "href" : "http://localhost:8081/api/profile/animaux" } } }
```

- **Repository encore exporté** : `AnimalRepository`, le seul qui porte `@RepositoryRestResource` (`PersonRepository`, `SpeciesRepository` et `RoleRepository` ne le sont plus).
- **Écart** : aucun, la prédiction était juste.

6. **Prédiction** : sans Data REST, plus rien ne répond sous `/api` en dehors de mes contrôleurs : `/api` et `/api/profile` → 404 (contre 200 et des `_links` à l'étape 5).

```
$ curl localhost:8081/api
HTTP/1.1 404   Content-Type: application/json
{"timestamp":"2026-12-07T09:49:05.498Z","status":404,"error":"Not Found","trace":"org.springframework.web.servlet.resource.NoResourceFoundException: No static resource api for request '/api'. …","message":"No static resource api.","path":"/api"}

$ curl localhost:8081/api/profile
HTTP/1.1 404   Content-Type: application/json
{"timestamp":"2026-12-07T09:49:05.567Z","status":404,"error":"Not Found","trace":"org.springframework.web.servlet.resource.NoResourceFoundException: No static resource api/profile for request '/api/profile'. …","message":"No static resource api/profile.","path":"/api/profile"}
```

- **La règle « un animal a un nom »** : je n'avais pas écrit `AnimalEvents`, elle est portée par `AnimalForm`, avec `@NotBlank` (et `@Size(max = 50)`) sur `name` ; un `POST /api/animaux` avec `"name":""` répond 400 (`MethodArgumentNotValidException … field 'name': rejected value []`).
- **Comparaison avec l'étape 5** : `/api` et `/api/profile` passent de 200 (`_links` de Data REST) à 404 ; plus aucun repository n'est exporté, seuls mes contrôleurs répondent sous `/api`.
- **Écart** : aucun, la prédiction était juste.

### **Les codes**

7. **Prédiction** (colonne « Prévu », écrite avant d'exécuter) :

| Requête                        | Prévu | Obtenu | Après correction |
| ------------------------------ | ----- | ------ | ---------------- |
| GET /api/animaux/1             | 200, `AnimalDto` de Rex | 200, `{"id":1,"name":"Rex",…,"espece":"Chien"}` | — |
| POST /api/animaux (Filou)      | 201, `Location: …/api/animaux/8` + `AnimalDto` | 201, `Location: http://localhost:8081/api/animaux/8` | — |
| DELETE /api/animaux/<Filou>    | 204, sans corps | 204, sans corps | — |
| GET /api/animaux/99            | 404, « Aucun animal d'identifiant 99 » | 404, `"message":"Aucun animal d'identifiant 99"` | — |
| DELETE /api/animaux/99         | 404, « Aucun animal d'identifiant 99 » | 404, `"message":"Aucun animal d'identifiant 99"` | — |
| DELETE /api/animaux/1          | 500 : Rex est adopté par Léa, la clé étrangère de `person_animals` refuse | 500, `could not execute statement … constraint [fk_person_animals_animal]` | attend le TP 10 |

POST (Filou) :
```
HTTP/1.1 201
Location: http://localhost:8081/api/animaux/8
Content-Type: application/json

{"id":8,"name":"Filou","sex":"M","color":"Gris","espece":"Chien"}
```

Ligne du journal qui donne la cause du 500 de `DELETE /api/animaux/1` :
```
2026-12-07T10:51:26.152+01:00  WARN 66139 --- [bestioles] [nio-8081-exec-8] org.hibernate.orm.jdbc.error             : (conn=5) Cannot delete or update a parent row: a foreign key constraint fails (`bestioles`.`person_animals`, CONSTRAINT `fk_person_animals_animal` FOREIGN KEY (`animals_id`) REFERENCES `animal` (`id`))
```

- **Écart** : aucun, toutes les réponses sont celles prévues ; aucune ne contredit le tableau du cours sauf `DELETE /api/animaux/1` (Rex appartient à Léa), qui attend le TP 10.
