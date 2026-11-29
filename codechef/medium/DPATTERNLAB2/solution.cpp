        environment = "Development";
        version = "1.0";
    }

    public static ConfigurationManager getInstance() {
        return INSTANCE;
    }

    public String getApplicationName() {
        return applicationName;
    }

    public String getEnvironment() {
        return environment;
    }

    public String getVersion() {
        return version;
    }

    public void updateConfiguration(String environment, String version) {
        this.environment = environment;
        this.version = version;
    }
}