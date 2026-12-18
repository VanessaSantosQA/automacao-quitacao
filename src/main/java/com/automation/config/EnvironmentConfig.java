package com.automation.config;

public final class EnvironmentConfig {

    private EnvironmentConfig() {
    }

    public static String getEnvironment() {

        String environment = System.getProperty("env");

        if (environment == null || environment.isBlank()) {
            environment = System.getenv("ENV");
        }

        if (environment == null || environment.isBlank()) {
            // Sem ambiente informado, usa o mesmo padrão do ConfigReader ("test").
            environment = ConfigReader.getOptional("environment", "test");
        }

        return environment.trim().toLowerCase();
    }

    public static String getBaseUrl() {

        String environment = getEnvironment();
        String baseUrl;

        try {
            baseUrl = ConfigReader.get("base.url." + environment);
        } catch (IllegalStateException e) {
            baseUrl = ConfigReader.get("base.url");
        }

        return resolverClasspath(baseUrl);
    }

    /**
     * Permite usar "classpath:arquivo.html" no base.url,
     * para que a página de teste funcione em qualquer máquina e no CI,
     * sem caminho fixo do computador local.
     */
    private static String resolverClasspath(String baseUrl) {

        String prefixo = "classpath:";

        if (!baseUrl.startsWith(prefixo)) {
            return baseUrl;
        }

        String recurso = baseUrl.substring(prefixo.length());
        java.net.URL url = EnvironmentConfig.class
                .getClassLoader()
                .getResource(recurso);

        if (url == null) {
            throw new IllegalStateException(
                    "Recurso não encontrado no classpath: " + recurso
            );
        }

        try {
            // Formato file:///... aceito por todos os navegadores.
            return java.nio.file.Path.of(url.toURI()).toUri().toString();
        } catch (java.net.URISyntaxException | IllegalArgumentException
                 | java.nio.file.FileSystemNotFoundException e) {
            return url.toString();
        }
    }
}
