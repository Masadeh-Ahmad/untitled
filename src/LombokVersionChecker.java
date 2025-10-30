import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.Properties;
import java.util.jar.Attributes;
import java.util.jar.Manifest;

/**
 * Utility class to check Lombok version at runtime
 */
public class LombokVersionChecker {
    
    public static void main(String[] args) {
        System.out.println("=== Lombok Version Checker ===\n");
        
        // Method 1: Try to get from Lombok package
        checkFromPackage();
        
        // Method 2: Try to get from JAR manifest
        checkFromManifest();
        
        // Method 3: Show how to check in build files
        showBuildFileInstructions();
    }
    
    /**
     * Method 1: Check version from Package information
     */
    private static void checkFromPackage() {
        try {
            // This requires Lombok to be on the classpath
            Class<?> lombokClass = Class.forName("lombok.Lombok");
            Package pkg = lombokClass.getPackage();
            
            String version = pkg.getImplementationVersion();
            if (version != null) {
                System.out.println("✓ Lombok version (from package): " + version);
            } else {
                System.out.println("✗ Lombok version not available from package metadata");
            }
        } catch (ClassNotFoundException e) {
            System.out.println("✗ Lombok not found on classpath");
        }
        System.out.println();
    }
    
    /**
     * Method 2: Check version from JAR manifest
     */
    private static void checkFromManifest() {
        try {
            Class<?> lombokClass = Class.forName("lombok.Lombok");
            String classPath = lombokClass.getResource("Lombok.class").toString();
            
            if (classPath.startsWith("jar:")) {
                String manifestPath = classPath.substring(0, classPath.lastIndexOf("!") + 1) + 
                                     "/META-INF/MANIFEST.MF";
                
                Manifest manifest = new Manifest(new URL(manifestPath).openStream());
                Attributes attrs = manifest.getMainAttributes();
                
                String version = attrs.getValue("Implementation-Version");
                if (version != null) {
                    System.out.println("✓ Lombok version (from manifest): " + version);
                } else {
                    System.out.println("✗ Version not in manifest");
                }
            }
        } catch (Exception e) {
            System.out.println("✗ Could not read Lombok manifest: " + e.getMessage());
        }
        System.out.println();
    }
    
    /**
     * Method 3: Show instructions for checking in build files
     */
    private static void showBuildFileInstructions() {
        System.out.println("=== How to Check Lombok Version in Build Files ===\n");
        
        System.out.println("For Maven projects:");
        System.out.println("  1. Run: mvn help:evaluate -Dexpression=lombok.version -q -DforceStdout");
        System.out.println("  2. Or: mvn dependency:tree | grep lombok");
        System.out.println("  3. Or: Check effective-pom.xml");
        System.out.println();
        
        System.out.println("For Gradle projects:");
        System.out.println("  1. Run: ./gradlew dependencyInsight --dependency lombok");
        System.out.println("  2. Or: ./gradlew dependencies | grep lombok");
        System.out.println();
        
        System.out.println("Online:");
        System.out.println("  1. Visit: https://repo1.maven.org/maven2/org/springframework/boot/");
        System.out.println("            spring-boot-dependencies/{version}/");
        System.out.println("  2. Open the POM file and search for 'lombok.version'");
        System.out.println();
        
        System.out.println("Example Spring Boot to Lombok version mapping:");
        System.out.println("  Spring Boot 3.2.x → Lombok 1.18.30");
        System.out.println("  Spring Boot 3.1.x → Lombok 1.18.28-1.18.30");
        System.out.println("  Spring Boot 3.0.x → Lombok 1.18.24");
        System.out.println("  Spring Boot 2.7.x → Lombok 1.18.24");
    }
}
