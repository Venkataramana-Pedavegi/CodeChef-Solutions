# DPATTERNLAB2

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Application Configuration Manager

Implement the  **Singleton Design Pattern**  so that an application uses one shared configuration manager throughout its execution.

 **Problem Statement** 

An enterprise application stores common configuration information such as:

- Application name
- Environment
- Version

Different parts of the application need to read and update this configuration.

If every component creates its own configuration manager, the application may contain multiple copies of the configuration with different values.

Implement `ConfigurationManager` so that the application maintains  **only one shared instance**.

 **Task** 

- ConfigurationManager.java
- Complete this class using the Singleton Design Pattern.
- Your implementation must ensure that: Other classes cannot directly create a ConfigurationManager object. The application maintains only one instance of ConfigurationManager. getInstance() always returns the same instance. Configuration values can be read using the provided getter methods. Configuration values can be changed using updateConfiguration(). Changes made through one reference must be visible through every other reference obtained using getInstance().
- The initial configuration should be: Application Name: EnterpriseApp Environment: Development Version: 1.0

 **File You Should Not Modify** 

- Codechef.java

 **Expected Output** 

```
Application Name: EnterpriseApp
Environment: Development
Version: 1.0
Same Instance: true

Updated Configuration
Application Name: EnterpriseApp
Environment: Production
Version: 2.0

```

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-29T14:15:53.288Z  

```cpp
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
```

---

[View on CodeChef](https://www.codechef.com/problems/DPATTERNLAB2)