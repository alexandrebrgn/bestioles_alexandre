## Socle

**Générer le projet**

1. J'ai pris la version 25 temurin depuis Project Structure de IntelliJ, et comme c'est le PC d'entreprise qui est en java 21, j'ai choisi d'appliquer la version 25 seulement à mon termianl que je vais utiliser pour ce projet :

```bash
    export JAVA_HOME=$HOME/.jdks/temurin-25.0.5.1
    export PATH="$JAVA_HOME/bin:$PATH"
    java -version
```
2. Dans `pom.xml`, notez dans `NOTES.md` **chaque** dépendance déclarée (son `artifactId`, et son
   `scope` s'il y en a un), puis combien portent une balise `<version>`. D'où viennent les versions
   des autres ? Une phrase.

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
   git add .
   git commit -m "Projet généré sur start.spring.io"
   ```

4. **Prédiction** : le projet généré contient déjà un test. Que vérifie-t-il ? Notez-le, puis
   lancez :

   ```bash
   ./mvnw verify
   ```

   Le premier lancement télécharge Maven et les dépendances : quelques minutes. Collez la ligne
   `Tests run:` du résumé et la ligne `BUILD …`.

**Lancer, puis appeler**

5. Lancez l'application :

   ```bash
   ./mvnw spring-boot:run
   ```

   S'il échoue, collez le bloc `APPLICATION FAILED TO START` complet, puis relancez sur un autre
   port :

   ```bash
   ./mvnw spring-boot:run -Dspring-boot.run.arguments=--server.port=8081
   ```

   Collez la ligne `Started BestiolesApplication in …` du démarrage réussi.
6. Dans un second terminal, appelez la sonde de santé et collez la réponse :

   ```bash
   curl localhost:8081/actuator/health
   ```

**Le premier endpoint**

7. Créez `HelloController` dans le package `org.sebsy.bestioles.web`. Il répond à `GET /hello` par
   le texte `Bonjour, <nom> !`, où `<nom>` vient du paramètre de requête `name`, facultatif, qui
   vaut `monde` quand il est absent. La classe n'a pas besoin d'être `public`.
8. Redémarrez. Pour chacun des trois appels, écrivez d'abord la réponse attendue, puis exécutez et
   collez la réponse obtenue :

   ```bash
   curl "localhost:8081/hello?name=Lea"
   curl localhost:8081/hello
   curl "localhost:8081/hello?name="
   ```

9. Application lancée, remplacez `Bonjour` par `Salut`, puis recompilez sans l'arrêter :
   *Build > Build Project* dans IntelliJ, ou `./mvnw compile` dans un autre terminal. Rappelez
   `/hello`. Collez la nouvelle ligne `Started BestiolesApplication in … (process running for …)`
   du premier terminal, et expliquez pourquoi les deux durées diffèrent autant. Remettez
   `Bonjour`.

<details>
<summary>Rien ne se passe après la recompilation</summary>

DevTools surveille le dossier `target/classes`. Un IDE qui compile ailleurs, ou qui ne compile qu'à
la demande, ne déclenche rien. Vérifiez que votre IDE construit le projet avec Maven, ou utilisez
`./mvnw compile`.

</details>

10. **Prédiction** : laissez `HelloController` où il est, et déplacez cette fois
    `BestiolesApplication` dans un package `org.sebsy.bestioles.app`. Écrivez ce que va répondre
    `curl -i localhost:8081/hello` (code HTTP compris), redémarrez, appelez, collez la ligne de
    statut et le corps. Expliquez l'écart en une phrase, puis remettez la classe à sa place et
    vérifiez que `./mvnw verify` repasse.

Vous vous arrêtez ici ? Passez à l'étape 15 pour commiter.

