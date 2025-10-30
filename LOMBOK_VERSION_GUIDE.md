# How to Get Lombok Version from Spring BOM

## Overview
Spring Boot's BOM (Bill of Materials) manages dependency versions, including Lombok. Here are several ways to find the Lombok version:

---

## Method 1: Maven - Check Effective POM

If you're using Maven with Spring Boot, add this to your `pom.xml`:

```xml
<parent>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-parent</artifactId>
    <version>3.2.0</version> <!-- Your Spring Boot version -->
</parent>
```

Then run:
```bash
mvn help:effective-pom | grep -A 5 lombok
```

---

## Method 2: Maven Dependency Tree

Run this command to see all managed dependencies:
```bash
mvn dependency:tree
```

Or specifically for Lombok:
```bash
mvn dependency:tree | grep lombok
```

---

## Method 3: Check Spring Boot Dependencies POM Directly

### For Maven:
1. Go to Maven Central: https://repo1.maven.org/maven2/org/springframework/boot/spring-boot-dependencies/
2. Choose your Spring Boot version (e.g., `3.2.0/`)
3. Open `spring-boot-dependencies-{version}.pom`
4. Search for `lombok.version`

Example URL for Spring Boot 3.2.0:
https://repo1.maven.org/maven2/org/springframework/boot/spring-boot-dependencies/3.2.0/spring-boot-dependencies-3.2.0.pom

---

## Method 4: Gradle - Check Resolved Versions

For Gradle projects using Spring Boot plugin:

```gradle
plugins {
    id 'org.springframework.boot' version '3.2.0'
    id 'io.spring.dependency-management' version '1.1.4'
}
```

Then run:
```bash
./gradlew dependencies | grep lombok
```

Or:
```bash
./gradlew dependencyInsight --dependency lombok
```

---

## Method 5: Programmatic Approach (Java)

You can query the version at runtime:

```java
import java.io.InputStream;
import java.util.Properties;

public class LombokVersionFinder {
    public static void main(String[] args) {
        try {
            // Method 1: From Lombok JAR manifest
            Package lombokPackage = lombok.Lombok.class.getPackage();
            String version = lombokPackage.getImplementationVersion();
            System.out.println("Lombok version: " + version);
            
        } catch (Exception e) {
            System.out.println("Could not determine Lombok version");
        }
    }
}
```

---

## Method 6: Using Maven Help Plugin

Create a simple command to show all properties from Spring Boot BOM:

```bash
mvn help:evaluate -Dexpression=lombok.version -q -DforceStdout
```

This will directly output the Lombok version managed by your Spring Boot BOM.

---

## Method 7: Check Spring Boot GitHub Repository

1. Go to: https://github.com/spring-projects/spring-boot
2. Navigate to: `spring-boot-project/spring-boot-dependencies/pom.xml`
3. Search for `<lombok.version>`

---

## Example Maven Configuration

Here's a complete example showing proper Lombok setup with Spring Boot:

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 
         http://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>
    
    <parent>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-parent</artifactId>
        <version>3.2.0</version>
    </parent>
    
    <groupId>com.example</groupId>
    <artifactId>demo</artifactId>
    <version>1.0.0</version>
    
    <dependencies>
        <!-- Lombok - version managed by Spring Boot BOM -->
        <dependency>
            <groupId>org.projectlombok</groupId>
            <artifactId>lombok</artifactId>
            <!-- No version needed - inherited from parent BOM -->
            <optional>true</optional>
        </dependency>
    </dependencies>
</project>
```

---

## Example Gradle Configuration

```gradle
plugins {
    id 'java'
    id 'org.springframework.boot' version '3.2.0'
    id 'io.spring.dependency-management' version '1.1.4'
}

dependencies {
    // Version automatically managed by Spring Boot BOM
    compileOnly 'org.projectlombok:lombok'
    annotationProcessor 'org.projectlombok:lombok'
}
```

---

## Quick Reference: Lombok Versions by Spring Boot Version

| Spring Boot Version | Lombok Version |
|-------------------|---------------|
| 3.2.0             | 1.18.30       |
| 3.1.5             | 1.18.30       |
| 3.1.0             | 1.18.28       |
| 3.0.0             | 1.18.24       |
| 2.7.x             | 1.18.24       |
| 2.6.x             | 1.18.22       |

**Note:** These versions may vary with patch releases. Always check the specific BOM for your version.

---

## Best Practices

1. **Don't specify Lombok version manually** - Let Spring Boot BOM manage it
2. **Use `optional=true` in Maven** - Lombok is only needed at compile time
3. **Use `compileOnly` in Gradle** - Same reasoning as above
4. **Keep Spring Boot updated** - Get latest Lombok versions and bug fixes

---

## Troubleshooting

If you need to override the Lombok version (not recommended):

### Maven:
```xml
<properties>
    <lombok.version>1.18.32</lombok.version>
</properties>
```

### Gradle:
```gradle
ext['lombok.version'] = '1.18.32'
```
