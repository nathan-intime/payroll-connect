# Payroll Connect

## About

## Build Notes

### Spotless (Code Formatting)

This project uses **Spotless** with **google-java-format** to enforce consistent Java formatting across all modules.

Formatting is:
- **Mandatory** (enforced in CI)
- **Deterministic** (no IDE-specific formatting)
- **Applied uniformly** across the entire multi-module build

#### Commands

Format code locally:
```shell
./gradlew spotlessApply
```

Note: **Note:** If you see formatter-related failures, verify your Gradle JVM with `./gradlew --version`; currentl set for version 21.

### Java Versions & Build Configuration

This project intentionally uses multiple Java versions, each for a specific purpose. This is by design and avoids known **tooling incompatibilities** while still allowing us to target Java 25 for production code.

| Concern                        | Java Version    | Why                                                      |
| ------------------------------ | --------------- | -------------------------------------------------------- |
| Gradle runtime (CLI, Spotless) | **Java 21**     | Required for Spotless / google-java-format compatibility |
| Compilation                    | **Java 25**     | Target language level for production code                |
| Tests                          | **Java 25**     | Tests run against the same Java version as production    |
| Local switching                | Shell functions | Developer convenience                                    |

To run our build process ensure your local `JAVA_HOME` configuration is set to version 21.

To switch between java version this script added to your shell configuration can be used.  Enter `java21` to switch to your configured java 21 version.

```shell
# Java 17
function java17() {
    export JAVA_HOME=$(/usr/libexec/java_home -v 17 -F "Temurin")
    export PATH="$JAVA_HOME/bin:$PATH"
    echo "JAVA_HOME set to Java 17(Temurin)"
    java -version
}

# Java 21
function java21() {
    export JAVA_HOME=$(/usr/libexec/java_home -v 21 -F "Temurin")
    export PATH="$JAVA_HOME/bin:$PATH"
    echo "JAVA_HOME set to Java 21(Temurin)"
    java -version
}

# Java 25
function java25() {
    export JAVA_HOME=$(/usr/libexec/java_home -v 25 -F "Temurin")
    export PATH="$JAVA_HOME/bin:$PATH"
    echo "JAVA_HOME set to Java 25(Temurin)"
    java -version
}
```

Example:

```shell
java21            # ensure Gradle runtime compatibility
./gradlew build   # compile + test on Java 25 via toolchains
```
