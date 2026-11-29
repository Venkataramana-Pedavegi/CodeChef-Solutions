# WEBSERLAB01

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Weather Information Service - Lab

Understand the roles of a  **service provider, service consumer, service endpoint, and service contract**  by building a small Java-based service simulation.

 **Problem Statement** 

A weather application provides temperature information for different cities.

The system consists of two independent parts:

- A Weather Service that provides temperature information.
- A Weather Client that requests information from the service.

The client should not contain the actual weather-processing logic. It should request the required information from the service through a defined contract.

Build the system so that the following service operation is available:

```
getTemperature(String city)

```

The service should support these cities:

```
Delhi       32
Mumbai      29
Bengaluru   24

```

For any unsupported city, the service should return:

```
City not found

```

 **Service Contract** 

The service exposes the operation:

```
getTemperature(city)

```

For a valid city, the response should follow:

```
<city>: <temperature>°C

```

Example:

```
Delhi: 32°C

```

 **Files to Complete** 

 **`WeatherService.java`** 

Implement the service provider.

It should:

- Follow WeatherServiceContract.
- Store the supported city temperatures.
- Return the correct response for a requested city.
- Return City not found for an unsupported city.

 **`WeatherClient.java`** 

Implement the service consumer.

It should:

- Receive access to the weather service through the service contract.
- Request temperature information from the provider.
- Display the response received from the service.

The client should not contain city-temperature data or weather-processing logic.

 **Files Already Provided** 

```
WeatherServiceContract.java
Codechef.java

```

Do not modify these files.

 **Expected Behaviour** 

The application should request weather information for:

```
Delhi
Bengaluru
Chennai

```

Expected output:

```
Delhi: 32°C
Bengaluru: 24°C
City not found

```

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-29T14:19:12.197Z  

```cpp
        temperatures.put("Bengaluru", 24);
    }

    @Override
    public String getTemperature(String city) {
        if (city == null || !temperatures.containsKey(city)) {
            return "City not found";
        }

        return city + ": " + temperatures.get(city) + "°C";
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/WEBSERLAB01)