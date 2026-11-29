# DPATTERNLAB3

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Observer Design Pattern - Lab

You are given a partially implemented  **Weather Station Notification System**  that uses the  **Observer Design Pattern**.

A `WeatherStation` acts as the  **Subject/Publisher**, while multiple `Smartphone` objects act as  **Observers/Subscribers**.

Whenever the weather station broadcasts an update, every currently subscribed smartphone must receive a notification.

The `Observer` interface and the `Codechef` driver class are already implemented. Your task is to complete the missing Observer Pattern logic in `WeatherStation.java` and `Smartphone.java`.

 **Files to Complete** 

You must modify only:

```
WeatherStation.java
Smartphone.java

```

Do not modify:

```
Observer.java
Codechef.java

```

 **1. Complete `WeatherStation.java`** 

The `WeatherStation` class already stores:

- the weather station name
- a collection of subscribed observers

Complete the following methods:

```
void attach(Observer observer);
void detach(Observer observer);
void notifyObservers();

```

 **`attach(Observer observer)`** 

Add the given observer to the subscription list.

The same observer must not be added more than once.

For example, if the same object is attached twice:

```
station.attach(phone1);
station.attach(phone1);

```

`phone1` should still receive only one notification.

 **`detach(Observer observer)`** 

Remove the given observer from the subscription list.

If the observer is not currently subscribed, the method should simply do nothing and must not produce an error.

 **`notifyObservers()`** 

Notify every currently subscribed observer by calling:

```
observer.update(this);

```

Each subscribed observer must be notified exactly once.

 **2. Complete `Smartphone.java`** 

`Smartphone` already implements the `Observer` interface.

Complete:

```
public void update(WeatherStation subject)

```

When an update is received, print:

```
Smartphone user notified by <station_name>

```

Obtain the station name using:

```
subject.getName()

```

For example, if the station name is `City Weather Station`, print:

```
Smartphone user notified by City Weather Station

```

 **Program Flow** 

Initially, three smartphones are subscribed:

```
WeatherStation
    |
    +-- Smartphone 1
    +-- Smartphone 2
    +-- Smartphone 3

```

When `notifyObservers()` is called, all three smartphones receive the update.

Then Smartphone 2 is detached:

```
WeatherStation
    |
    +-- Smartphone 1
    +-- Smartphone 3

```

The next call to `notifyObservers()` should notify only the two remaining subscribers.

 **Expected Output** 

```
First weather update:
Smartphone user notified by City Weather Station
Smartphone user notified by City Weather Station
Smartphone user notified by City Weather Station

Second weather update:
Smartphone user notified by City Weather Station
Smartphone user notified by City Weather Station

```

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-29T14:16:29.553Z  

```cpp
    }

    public void detach(Observer observer) {
        observers.remove(observer);
    }

    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(this);
        }
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/DPATTERNLAB3)