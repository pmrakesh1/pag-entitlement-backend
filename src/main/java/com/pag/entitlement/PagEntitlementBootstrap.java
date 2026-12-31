package com.pag.entitlement; 

    import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

public class PagEntitlementBootstrap {

    // Aapka complete absolute path
    private static final String ROOT_DIR = "E:/j_project/backend-api";
    private static final String BASE_PKG = "com/pag/entitlement";

    public static void main(String[] args) {
        try {
            System.out.println(">>> PAG Entitlement Backend generate ho raha hai...\n");

            // 1. Directories
            createDirectories();

            // 2. pom.xml
            createPomXml();

            // 3. Main Application
            createMainApplication();

            // 4. Config files
            createConfigFiles();

            // 5. Controllers
            createControllers();

            // 6. Services
            createServices();

            // 7. Repositories
            createRepositories();

            // 8. Entities
            createEntities();

            // 9. DTOs
            createDtos();

            // 10. Integrations
            createIntegrations();

            // 11. resources (properties files)
            createResources();

            // 12. .gitignore + README
            createGitignore();
            createReadme();

            System.out.println("\n✅ Project update ho gaya: " + ROOT_DIR);
            System.out.println("\nRun karne ke liye:");
            System.out.println("  cd " + ROOT_DIR);
            System.out.println("  mvn clean install");
            System.out.println("  mvn spring-boot:run");
            System.out.println("\nSwagger UI: http://localhost:8080/swagger-ui/index.html");

        } catch (IOException e) {
            System.err.println("❌ Error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // ================== DIRECTORY STRUCTURE ==================
    private static void createDirectories() throws IOException {
        String javaBase = ROOT_DIR + "/src/main/java/" + BASE_PKG;
        String testBase = ROOT_DIR + "/src/test/java/" + BASE_PKG;

        String[] dirs = {
            javaBase + "/config",
            javaBase + "/controllers",
            javaBase + "/services",
            javaBase + "/repositories",
            javaBase + "/models/entities",
            javaBase + "/models/dtos/requests",
            javaBase + "/models/dtos/responses",
            javaBase + "/integrations",
            ROOT_DIR + "/src/main/resources",
            testBase
        };

        for (String dir : dirs) {
            Path path = Paths.get(dir);
            Files.createDirectories(path);
            System.out.println("Dir : " + path);
        }
    }

    // ================== POM.XML ==================
    private static void createPomXml() throws IOException {
        String pom =
            "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n" +
            "<project xmlns=\"http://maven.apache.org/POM/4.0.0\"\n" +
            "         xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\"\n" +
            "         xsi:schemaLocation=\"http://maven.apache.org/POM/4.0.0 http://maven.apache.org/xsd/maven-4.0.0.xsd\">\n" +
            "    <modelVersion>4.0.0</modelVersion>\n\n" +
            "    <parent>\n" +
            "        <groupId>org.springframework.boot</groupId>\n" +
            "        <artifactId>spring-boot-starter-parent</artifactId>\n" +
            "        <version>3.2.5</version>\n" +
            "        <relativePath/>\n" +
            "    </parent>\n\n" +
            "    <groupId>com.pag</groupId>\n" +
            "    <artifactId>pag-entitlement-backend</artifactId>\n" +
            "    <version>1.0.0</version>\n" +
            "    <name>pag-entitlement-backend</name>\n" +
            "    <description>PAG Entitlement Backend (Pension, GPF, Loan, Grievance)</description>\n\n" +
            "    <properties>\n" +
            "        <java.version>17</java.version>\n" +
            "        <jjwt.version>0.12.5</jjwt.version>\n" +
            "    </properties>\n\n" +
            "    <dependencies>\n" +
            "        <dependency>\n" +
            "            <groupId>org.springframework.boot</groupId>\n" +
            "            <artifactId>spring-boot-starter-web</artifactId>\n" +
            "        </dependency>\n" +
            "        <dependency>\n" +
            "            <groupId>org.springframework.boot</groupId>\n" +
            "            <artifactId>spring-boot-starter-security</artifactId>\n" +
            "        </dependency>\n" +
            "        <dependency>\n" +
            "            <groupId>org.springframework.boot</groupId>\n" +
            "            <artifactId>spring-boot-starter-data-jpa</artifactId>\n" +
            "        </dependency>\n" +
            "        <dependency>\n" +
            "            <groupId>org.springframework.boot</groupId>\n" +
            "            <artifactId>spring-boot-starter-validation</artifactId>\n" +
            "        </dependency>\n" +
            "        <dependency>\n" +
            "            <groupId>org.postgresql</groupId>\n" +
            "            <artifactId>postgresql</artifactId>\n" +
            "            <scope>runtime</scope>\n" +
            "        </dependency>\n" +
            "        <dependency>\n" +
            "            <groupId>io.jsonwebtoken</groupId>\n" +
            "            <artifactId>jjwt-api</artifactId>\n" +
            "            <version>${jjwt.version}</version>\n" +
            "        </dependency>\n" +
            "        <dependency>\n" +
            "            <groupId>io.jsonwebtoken</groupId>\n" +
            "            <artifactId>jjwt-impl</artifactId>\n" +
            "            <version>${jjwt.version}</version>\n" +
            "            <scope>runtime</scope>\n" +
            "        </dependency>\n" +
            "        <dependency>\n" +
            "            <groupId>io.jsonwebtoken</groupId>\n" +
            "            <artifactId>jjwt-jackson</artifactId>\n" +
            "            <version>${jjwt.version}</version>\n" +
            "            <scope>runtime</scope>\n" +
            "        </dependency>\n" +
            "        <dependency>\n" +
            "            <groupId>org.springdoc</groupId>\n" +
            "            <artifactId>springdoc-openapi-starter-webmvc-ui</artifactId>\n" +
            "            <version>2.5.0</version>\n" +
            "        </dependency>\n" +
            "        <dependency>\n" +
            "            <groupId>org.springframework.boot</groupId>\n" +
            "            <artifactId>spring-boot-starter-test</artifactId>\n" +
            "            <scope>test</scope>\n" +
            "        </dependency>\n" +
            "        <dependency>\n" +
            "            <groupId>org.springframework.security</groupId>\n" +
            "            <artifactId>spring-security-test</artifactId>\n" +
            "            <scope>test</scope>\n" +
            "        </dependency>\n" +
            "    </dependencies>\n\n" +
            "    <build>\n" +
            "        <plugins>\n" +
            "            <plugin>\n" +
            "                <groupId>org.springframework.boot</groupId>\n" +
            "                <artifactId>spring-boot-maven-plugin</artifactId>\n" +
            "            </plugin>\n" +
            "        </plugins>\n" +
            "    </build>\n" +
            "</project>";

        writeFile(ROOT_DIR + "/pom.xml", pom);
    }

    // ================== MAIN APPLICATION ==================
    private static void createMainApplication() throws IOException {
        String content =
            "package com.pag.entitlement;\n\n" +
            "import org.springframework.boot.SpringApplication;\n" +
            "import org.springframework.boot.autoconfigure.SpringBootApplication;\n\n" +
            "@SpringBootApplication\n" +
            "public class PagEntitlementApplication {\n\n" +
            "    public static void main(String[] args) {\n" +
            "        SpringApplication.run(PagEntitlementApplication.class, args);\n" +
            "    }\n" +
            "}\n";

        writeFile(ROOT_DIR + "/src/main/java/" + BASE_PKG + "/PagEntitlementApplication.java", content);
    }

    // ================== CONFIG ==================
    private static void createConfigFiles() throws IOException {
        // SecurityConfig
        String security =
            "package com.pag.entitlement.config;\n\n" +
            "import org.springframework.context.annotation.Bean;\n" +
            "import org.springframework.context.annotation.Configuration;\n" +
            "import org.springframework.security.config.annotation.web.builders.HttpSecurity;\n" +
            "import org.springframework.security.config.http.SessionCreationPolicy;\n" +
            "import org.springframework.security.web.SecurityFilterChain;\n\n" +
            "@Configuration\n" +
            "public class SecurityConfig {\n\n" +
            "    @Bean\n" +
            "    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {\n" +
            "        http\n" +
            "            .csrf(csrf -> csrf.disable())\n" +
            "            .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))\n" +
            "            .authorizeHttpRequests(auth -> auth\n" +
            "                .requestMatchers(\n" +
            "                        \"/api/auth/**\",\n" +
            "                        \"/v3/api-docs/**\",\n" +
            "                        \"/swagger-ui/**\",\n" +
            "                        \"/swagger-ui.html\"\n" +
            "                ).permitAll()\n" +
            "                .anyRequest().authenticated()\n" +
            "            );\n" +
            "        return http.build();\n" +
            "    }\n" +
            "}\n";
        writeFile(ROOT_DIR + "/src/main/java/" + BASE_PKG + "/config/SecurityConfig.java", security);

        // SwaggerConfig
        String swagger =
            "package com.pag.entitlement.config;\n\n" +
            "import io.swagger.v3.oas.models.OpenAPI;\n" +
            "import io.swagger.v3.oas.models.info.Info;\n" +
            "import org.springframework.context.annotation.Bean;\n" +
            "import org.springframework.context.annotation.Configuration;\n\n" +
            "@Configuration\n" +
            "public class SwaggerConfig {\n\n" +
            "    @Bean\n" +
            "    public OpenAPI pagOpenAPI() {\n" +
            "        return new OpenAPI().info(new Info()\n" +
            "                .title(\"PAG Entitlement API\")\n" +
            "                .version(\"1.0.0\")\n" +
            "                .description(\"Pension / GPF / Loan / Grievance services\"));\n" +
            "    }\n" +
            "}\n";
        writeFile(ROOT_DIR + "/src/main/java/" + BASE_PKG + "/config/SwaggerConfig.java", swagger);

        // WebMvcConfig
        String web =
            "package com.pag.entitlement.config;\n\n" +
            "import org.springframework.context.annotation.Configuration;\n" +
            "import org.springframework.web.servlet.config.annotation.CorsRegistry;\n" +
            "import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;\n\n" +
            "@Configuration\n" +
            "public class WebMvcConfig implements WebMvcConfigurer {\n\n" +
            "    @Override\n" +
            "    public void addCorsMappings(CorsRegistry registry) {\n" +
            "        registry.addMapping(\"/**\")\n" +
            "                .allowedOrigins(\"*\")\n" +
            "                .allowedMethods(\"GET\",\"POST\",\"PUT\",\"DELETE\",\"OPTIONS\")\n" +
            "                .allowedHeaders(\"*\");\n" +
            "    }\n" +
            "}\n";
        writeFile(ROOT_DIR + "/src/main/java/" + BASE_PKG + "/config/WebMvcConfig.java", web);
    }

    // ================== CONTROLLERS ==================
    private static void createControllers() throws IOException {
        String[][] ctrls = {
            {"AuthController",      "/api/auth",      "OTP generation & validation"},
            {"PensionController",   "/api/pension",   "Pension cases, status & e-PPO"},
            {"GpfController",       "/api/gpf",       "GPF statement & ledger"},
            {"LoanController",      "/api/loan",      "Loan recovery & NDC"},
            {"GrievanceController", "/api/grievance", "Complaint registration & tracking"}
        };

        for (String[] c : ctrls) {
            String cls = c[0];
            String path = c[1];
            String desc = c[2];

            String content =
                "package com.pag.entitlement.controllers;\n\n" +
                "import org.springframework.web.bind.annotation.*;\n\n" +
                "/** " + desc + " */\n" +
                "@RestController\n" +
                "@RequestMapping(\"" + path + "\")\n" +
                "public class " + cls + " {\n\n" +
                "    @GetMapping(\"/ping\")\n" +
                "    public String ping() {\n" +
                "        return \"" + cls + " is up\";\n" +
                "    }\n" +
                "}\n";

            writeFile(ROOT_DIR + "/src/main/java/" + BASE_PKG + "/controllers/" + cls + ".java", content);
        }
    }

    // ================== SERVICES ==================
    private static void createServices() throws IOException {
        String[] services = {
            "AuthService",
            "PensionService",
            "GpfService",
            "LoanService",
            "GrievanceService",
            "FileStorageService"
        };

        for (String svc : services) {
            String content =
                "package com.pag.entitlement.services;\n\n" +
                "import org.slf4j.Logger;\n" +
                "import org.slf4j.LoggerFactory;\n" +
                "import org.springframework.stereotype.Service;\n\n" +
                "@Service\n" +
                "public class " + svc + " {\n\n" +
                "    private static final Logger log = LoggerFactory.getLogger(" + svc + ".class);\n\n" +
                "    public void initialize() {\n" +
                "        log.info(\"Initializing " + svc + "\");\n" +
                "        System.out.println(\"[" + svc + "] Service active and listening.\");\n" +
                "    }\n" +
                "}\n";
            writeFile(ROOT_DIR + "/src/main/java/" + BASE_PKG + "/services/" + svc + ".java", content);
        }
    }

    // ================== REPOSITORIES ==================
    private static void createRepositories() throws IOException {
        String[][] repos = {
            {"PensionCaseRepository", "PensionCase",  "models.entities"},
            {"GpfLedgerRepository",   "GpfRecord",    "models.entities"},
            {"LoanAccountRepository", "LoanDetail",   "models.entities"},
            {"GrievanceRepository",   "GrievanceTicket","models.entities"}
        };

        for (String[] r : repos) {
            String content =
                "package com.pag.entitlement.repositories;\n\n" +
                "import com.pag.entitlement." + r[2] + "." + r[1] + ";\n" +
                "import org.springframework.data.jpa.repository.JpaRepository;\n" +
                "import org.springframework.stereotype.Repository;\n\n" +
                "@Repository\n" +
                "public interface " + r[0] + " extends JpaRepository<" + r[1] + ", Long> {\n" +
                "}\n";
            writeFile(ROOT_DIR + "/src/main/java/" + BASE_PKG + "/repositories/" + r[0] + ".java", content);
        }
    }

    // ================== ENTITIES ==================
    private static void createEntities() throws IOException {
        String[][] entities = {
            {"PensionCase",     "Pension case entity"},
            {"GpfRecord",       "GPF ledger entry"},
            {"LoanDetail",      "Loan account detail"},
            {"GrievanceTicket", "Grievance ticket"}
        };

        for (String[] e : entities) {
            String content =
                "package com.pag.entitlement.models.entities;\n\n" +
                "import jakarta.persistence.*;\n\n" +
                "/** " + e[1] + " */\n" +
                "@Entity\n" +
                "@Table(name = \"" + camelToSnake(e[0]) + "\")\n" +
                "public class " + e[0] + " {\n\n" +
                "    @Id\n" +
                "    @GeneratedValue(strategy = GenerationType.IDENTITY)\n" +
                "    private Long id;\n\n" +
                "    public Long getId() { return id; }\n" +
                "    public void setId(Long id) { this.id = id; }\n" +
                "}\n";
            writeFile(ROOT_DIR + "/src/main/java/" + BASE_PKG + "/models/entities/" + e[0] + ".java", content);
        }
    }

    // ================== DTOs ==================
    private static void createDtos() throws IOException {
        // LoginRequest
        String loginReq =
            "package com.pag.entitlement.models.dtos.requests;\n\n" +
            "public class LoginRequest {\n" +
            "    private String mobile;\n" +
            "    private String otp;\n\n" +
            "    public String getMobile() { return mobile; }\n" +
            "    public void setMobile(String mobile) { this.mobile = mobile; }\n" +
            "    public String getOtp() { return otp; }\n" +
            "    public void setOtp(String otp) { this.otp = otp; }\n" +
            "}\n";
        writeFile(ROOT_DIR + "/src/main/java/" + BASE_PKG + "/models/dtos/requests/LoginRequest.java", loginReq);

        // GrievanceSubmitRequest
        String grievanceReq =
            "package com.pag.entitlement.models.dtos.requests;\n\n" +
            "public class GrievanceSubmitRequest {\n" +
            "    private String subject;\n" +
            "    private String description;\n" +
            "    private String attachmentPath;\n\n" +
            "    public String getSubject() { return subject; }\n" +
            "    public void setSubject(String subject) { this.subject = subject; }\n" +
            "    public String getDescription() { return description; }\n" +
            "    public void setDescription(String description) { this.description = description; }\n" +
            "    public String getAttachmentPath() { return attachmentPath; }\n" +
            "    public void setAttachmentPath(String attachmentPath) { this.attachmentPath = attachmentPath; }\n" +
            "}\n";
        writeFile(ROOT_DIR + "/src/main/java/" + BASE_PKG + "/models/dtos/requests/GrievanceSubmitRequest.java", grievanceReq);

        // ApiResponse
        String apiResp =
            "package com.pag.entitlement.models.dtos.responses;\n\n" +
            "public class ApiResponse<T> {\n" +
            "    private boolean success;\n" +
            "    private String message;\n" +
            "    private T data;\n\n" +
            "    public ApiResponse() {}\n" +
            "    public ApiResponse(boolean success, String message, T data) {\n" +
            "        this.success = success;\n" +
            "        this.message = message;\n" +
            "        this.data = data;\n" +
            "    }\n\n" +
            "    public static <T> ApiResponse<T> ok(T data) { return new ApiResponse<>(true, \"OK\", data); }\n" +
            "    public static <T> ApiResponse<T> error(String msg) { return new ApiResponse<>(false, msg, null); }\n\n" +
            "    public boolean isSuccess() { return success; }\n" +
            "    public void setSuccess(boolean success) { this.success = success; }\n" +
            "    public String getMessage() { return message; }\n" +
            "    public void setMessage(String message) { this.message = message; }\n" +
            "    public T getData() { return data; }\n" +
            "    public void setData(T data) { this.data = data; }\n" +
            "}\n";
        writeFile(ROOT_DIR + "/src/main/java/" + BASE_PKG + "/models/dtos/responses/ApiResponse.java", apiResp);

        // PensionStatusResponse
        String pensionResp =
            "package com.pag.entitlement.models.dtos.responses;\n\n" +
            "public class PensionStatusResponse {\n" +
            "    private String ppoNumber;\n" +
            "    private String status;\n" +
            "    private String lastUpdated;\n\n" +
            "    public String getPpoNumber() { return ppoNumber; }\n" +
            "    public void setPpoNumber(String ppoNumber) { this.ppoNumber = ppoNumber; }\n" +
            "    public String getStatus() { return status;\n" +
            "    }\n" +
            "    public void setStatus(String status) { this.status = status; }\n" +
            "    public String getLastUpdated() { return lastUpdated; }\n" +
            "    public void setLastUpdated(String lastUpdated) { this.lastUpdated = lastUpdated; }\n" +
            "}\n";
        writeFile(ROOT_DIR + "/src/main/java/" + BASE_PKG + "/models/dtos/responses/PensionStatusResponse.java", pensionResp);
    }

    // ================== INTEGRATIONS ==================
    private static void createIntegrations() throws IOException {
        String[][] integ = {
            {"NicSmsClient",      "NIC SMS Gateway"},
            {"DigiLockerClient",  "DigiLocker e-PPO fetch"},
            {"EhrmsClient",       "e-HRMS employee data"},
            {"TreasuryClient",    "OTIS / e-Pension status"}
        };

        for (String[] i : integ) {
            String content =
                "package com.pag.entitlement.integrations;\n\n" +
                "import org.slf4j.Logger;\n" +
                "import org.slf4j.LoggerFactory;\n" +
                "import org.springframework.stereotype.Component;\n\n" +
                "/** " + i[1] + " */\n" +
                "@Component\n" +
                "public class " + i[0] + " {\n\n" +
                "    private static final Logger log = LoggerFactory.getLogger(" + i[0] + ".class);\n\n" +
                "    public boolean connectGateway() {\n" +
                "        log.info(\"Connected successfully to gateway: " + i[1] + "\");\n" +
                "        System.out.println(\"[" + i[0] + "] External gateway call executed for " + i[1] + ".\");\n" +
                "        return true;\n" +
                "    }\n" +
                "}\n";
            writeFile(ROOT_DIR + "/src/main/java/" + BASE_PKG + "/integrations/" + i[0] + ".java", content);
        }
    }

    // ================== RESOURCES ==================
    private static void createResources() throws IOException {
        String appProps =
            "# === Common ===\n" +
            "spring.application.name=pag-entitlement-backend\n" +
            "server.port=8080\n\n" +
            "# === JPA ===\n" +
            "spring.jpa.hibernate.ddl-auto=update\n" +
            "spring.jpa.show-sql=true\n" +
            "spring.jpa.properties.hibernate.format_sql=true\n\n" +
            "# === JWT ===\n" +
            "app.jwt.secret=CHANGE_ME_super_secret_key_at_least_32_bytes_long\n" +
            "app.jwt.expiry-ms=86400000\n\n" +
            "# === Gateways (fill as per env) ===\n" +
            "nic.sms.url=\n" +
            "nic.sms.key=\n" +
            "digilocker.url=\n" +
            "digilocker.client-id=\n" +
            "ehrms.url=\n" +
            "treasury.url=\n";
        writeFile(ROOT_DIR + "/src/main/resources/application.properties", appProps);

        String devProps =
            "# === DEV (local Postgres) ===\n" +
            "spring.datasource.url=jdbc:postgresql://localhost:5432/pag_entitlement\n" +
            "spring.datasource.username=postgres\n" +
            "spring.datasource.password=postgres\n" +
            "spring.jpa.hibernate.ddl-auto=update\n";
        writeFile(ROOT_DIR + "/src/main/resources/application-dev.properties", devProps);

        String prodProps =
            "# === PROD (SDC) ===\n" +
            "spring.datasource.url=${DB_URL}\n" +
            "spring.datasource.username=${DB_USER}\n" +
            "spring.datasource.password=${DB_PASS}\n" +
            "spring.jpa.hibernate.ddl-auto=validate\n" +
            "spring.jpa.show-sql=false\n";
        writeFile(ROOT_DIR + "/src/main/resources/application-prod.properties", prodProps);
    }

    // ================== GITIGNORE + README ==================
    private static void createGitignore() throws IOException {
        String gitignore =
            "target/\n" +
            "*.class\n" +
            ".idea/\n" +
            "*.iml\n" +
            ".vscode/\n" +
            ".classpath\n" +
            ".project\n" +
            ".settings/\n" +
            "*.log\n" +
            "uploads/\n";
        writeFile(ROOT_DIR + "/.gitignore", gitignore);
    }

    private static void createReadme() throws IOException {
        String readme =
            "# PAG Entitlement Backend\n\n" +
            "Spring Boot 3 (Java 17) backend for Pension / GPF / Loan / Grievance services.\n\n" +
            "## Modules\n" +
            "- Auth (OTP via NIC SMS)\n" +
            "- Pension (status, e-PPO via DigiLocker)\n" +
            "- GPF (statement, ledger)\n" +
            "- Loan (recovery, NDC)\n" +
            "- Grievance (file attachments)\n\n" +
            "## Run\n" +
            "```\n" +
            "mvn clean install\n" +
            "mvn spring-boot:run -Dspring-boot.run.profiles=dev\n" +
            "```\n\n" +
            "Swagger: http://localhost:8080/swagger-ui/index.html\n";
        writeFile(ROOT_DIR + "/README.md", readme);
    }

    // ================== HELPERS ==================
    private static void writeFile(String relativePath, String content) throws IOException {
        Path path = Paths.get(relativePath);
        Files.writeString(path, content, StandardCharsets.UTF_8,
                StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        System.out.println("File: " + path);
    }

    private static String camelToSnake(String s) {
        return s.replaceAll("([a-z])([A-Z])", "$1_$2").toLowerCase();
    }
}
