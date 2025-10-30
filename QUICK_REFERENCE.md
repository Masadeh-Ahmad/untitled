# Lombok Version from Spring BOM - Quick Reference

## 🎯 TL;DR - Fastest Methods

### Maven (with Spring Boot parent)
```bash
mvn help:evaluate -Dexpression=lombok.version -q -DforceStdout
```

### Gradle (with Spring Boot plugin)
```bash
./gradlew dependencyInsight --dependency lombok
```

### Online (No Build Tool)
```
https://repo1.maven.org/maven2/org/springframework/boot/spring-boot-dependencies/{VERSION}/spring-boot-dependencies-{VERSION}.pom
```
→ Search for `<lombok.version>`

---

## 📋 All Methods

| Method | Command/Action | Speed |
|--------|---------------|-------|
| Maven evaluate | `mvn help:evaluate -Dexpression=lombok.version -q -DforceStdout` | ⚡ Fast |
| Maven tree | `mvn dependency:tree \| grep lombok` | 🐢 Slow |
| Maven effective-pom | `mvn help:effective-pom \| grep -A 5 lombok` | 🐢 Slow |
| Gradle insight | `./gradlew dependencyInsight --dependency lombok` | ⚡ Fast |
| Gradle tree | `./gradlew dependencies \| grep lombok` | 🐢 Slow |
| Online BOM | Visit Maven Central repo URL | ⚡ Fast |
| GitHub | Check Spring Boot source | 🐢 Manual |

---

## 🔧 Maven Setup

```xml
<parent>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-parent</artifactId>
    <version>3.2.0</version>
</parent>

<dependencies>
    <dependency>
        <groupId>org.projectlombok</groupId>
        <artifactId>lombok</artifactId>
        <!-- Version managed by BOM -->
        <optional>true</optional>
    </dependency>
</dependencies>
```

---

## 🔧 Gradle Setup

```gradle
plugins {
    id 'org.springframework.boot' version '3.2.0'
    id 'io.spring.dependency-management' version '1.1.4'
}

dependencies {
    compileOnly 'org.projectlombok:lombok'
    annotationProcessor 'org.projectlombok:lombok'
}
```

---

## 📊 Version Matrix

| Spring Boot | Lombok |
|-------------|--------|
| 3.3.x       | 1.18.32 |
| 3.2.x       | 1.18.30 |
| 3.1.x       | 1.18.28-30 |
| 3.0.x       | 1.18.24 |
| 2.7.x       | 1.18.24 |
| 2.6.x       | 1.18.22 |

*Note: Check specific BOM for exact version*

---

## ⚠️ Override Version (Not Recommended)

### Maven
```xml
<properties>
    <lombok.version>1.18.32</lombok.version>
</properties>
```

### Gradle
```gradle
ext['lombok.version'] = '1.18.32'
```

---

## ✅ Best Practices

1. ✓ Let Spring Boot BOM manage Lombok version
2. ✓ Use `optional=true` (Maven) or `compileOnly` (Gradle)
3. ✓ Keep Spring Boot updated for latest Lombok
4. ✗ Don't specify version manually unless necessary
5. ✗ Don't use `compile` scope in Gradle

---

## 🐛 Troubleshooting

**IDE not recognizing Lombok?**
- Enable annotation processing in IDE settings
- Install Lombok plugin for your IDE
- Rebuild project

**Version conflicts?**
- Check for explicit version declarations
- Run `mvn dependency:tree` or `./gradlew dependencies`
- Look for version overrides in parent POMs

**Wrong Lombok version?**
- Verify Spring Boot version in parent/plugin
- Check for property overrides
- Clear build cache and rebuild

---

## 📚 See Also

- `LOMBOK_VERSION_GUIDE.md` - Comprehensive guide
- `LombokVersionChecker.java` - Runtime version checker
- `pom.xml.example` - Maven configuration example
- `build.gradle.example` - Gradle configuration example
