# DPATTERNLAB4

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Dynamic Shipping Strategy

An e-commerce application supports multiple shipping methods. Each shipping method calculates the delivery charge differently.

Complete the partially implemented application using the  **Strategy Design Pattern**. Each shipping method must contain its own cost-calculation logic, while `ShippingContext` must work with any `ShippingStrategy` and allow the active strategy to be changed at runtime.

The required files are already provided. Complete only the missing parts described below.

 **Files to Complete** 

You must complete the following files:

```
ShippingStrategy.java
StandardShipping.java
ExpressShipping.java
SameDayShipping.java
ShippingContext.java
Main.java

```

 **1. `ShippingStrategy.java`** 

Complete the interface by declaring a method named `calculateCost` that:

- accepts the package weight as a double
- returns the calculated shipping cost as a double

The interface must contain only the common behavior required by all shipping strategies. Do not place any shipping-specific calculation in this file.

 **2. `StandardShipping.java`** 

Complete the `calculateCost()` method.

Standard shipping charges  **5 units per unit of package weight**.

For example, a package weighing `4.0` units should cost `20.0`.

 **3. `ExpressShipping.java`** 

Complete the `calculateCost()` method.

Express shipping charges:

- 10 units per unit of package weight
- an additional fixed charge of 20 units

For example, a package weighing `4.0` units should cost `60.0`.

 **4. `SameDayShipping.java`** 

Complete the `calculateCost()` method.

Same-day shipping charges:

- 15 units per unit of package weight
- an additional fixed charge of 50 units

For example, a package weighing `4.0` units should cost `110.0`.

 **5. `ShippingContext.java`** 

The class already contains a field for storing the currently selected `ShippingStrategy`.

Complete:

```
setStrategy(ShippingStrategy strategy)

```

so that the supplied strategy becomes the active strategy.

Also complete:

```
calculateShippingCost(double weight)

```

so that the calculation is performed by the currently selected strategy.

`ShippingContext` must not contain separate shipping calculations and must not use `if-else` or `switch` statements to identify the strategy type.

 **6. `Main.java`** 

The package weight and a `ShippingContext` object are already provided.

Complete the remaining code so that the same `ShippingContext` object is used to:

- Select StandardShipping and print its shipping cost.
- Change the strategy to ExpressShipping and print the new cost.
- Change the strategy to SameDayShipping and print the new cost.

This strategy change must happen at runtime using `setStrategy()`.

 **Expected Output** 

For the provided package weight of `4.0`:

```
Standard Shipping Cost: 20.0
Express Shipping Cost: 60.0
Same-Day Shipping Cost: 110.0

```

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-29T14:18:00.314Z  

```cpp
package com.strategy;

public class StandardShipping implements ShippingStrategy {

    @Override
    public double calculateCost(double weight) {
        return weight * 5;
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/DPATTERNLAB4)