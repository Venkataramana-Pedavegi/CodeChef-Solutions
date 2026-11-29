# HBPERLAB02

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Configure and Test Hibernate Second-Level Cache

A product catalog repeatedly reads the same product information from the database.

Hibernate's  **first-level cache**  belongs to a single `Session`. In contrast, the  **second-level cache**  is shared across different Hibernate sessions created by the same `SessionFactory`.

The project already includes:

- the Product entity;
- database setup;
- HibernateUtil;
- cacheable entity mapping;
- sample product data;
- required second-level cache dependencies.

Your task is to complete the second-level cache configuration and implement the cache observation logic.

 **Files to Modify** 

```
src/main/resources/hibernate.cfg.xml
src/main/java/com/hibernate/lab/SecondLevelCacheDemo.java

```

 **Part 1: Configure the Second-Level Cache** 

Complete `hibernate.cfg.xml` so that Hibernate:

- Enables the second-level cache.
- Uses Hibernate's JCache region factory.
- Uses the provided Caffeine JCache provider.
- Enables Hibernate statistics so that cache hits and misses can be measured.

Do not enable Hibernate's query cache. This lab focuses only on  **entity second-level caching**.

 **Part 2: Observe the Cache Across Sessions** 

Complete the following method in `SecondLevelCacheDemo.java`:

```
public CacheResult observeCache(long productId)

```

Your method must:

- Obtain the Hibernate Statistics object from the application's SessionFactory.
- Clear the existing statistics before starting the observation.
- Open the first Hibernate Session.
- Load the product identified by productId.
- Close the first session.
- Open a second Hibernate Session.
- Load the same product using the same productId.
- Close the second session.
- Read the second-level cache hit count from Hibernate statistics.
- Read the second-level cache miss count from Hibernate statistics.
- Return both values inside a CacheResult.

 **Expected Cache Behavior** 

The database setup clears the second-level cache before the observation begins.

Therefore:

- The first retrieval should produce a second-level cache miss because no cached entry exists yet.
- Hibernate can then store the product data in the second-level cache.
- The second retrieval uses a different Session.
- Because the second-level cache is shared across sessions, the second retrieval should produce a cache hit.

For the provided demonstration, the expected result is:

```
Second-level cache hits: 1
Second-level cache misses: 1

```

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-29T14:54:45.630Z  

```cpp

        <!-- Enable Hibernate second-level caching. -->
        <property name="hibernate.cache.use_second_level_cache">
            true
        </property>

        <!-- Use Hibernate's JCache region factory. -->
        <property name="hibernate.cache.region.factory_class">
            jcache
        </property>

        <!-- Use Caffeine as the JCache provider. -->
        <property name="hibernate.javax.cache.provider">
            com.github.benmanes.caffeine.jcache.spi.CaffeineCachingProvider
        </property>

        <!-- Enable Hibernate statistics. -->
        <property name="hibernate.generate_statistics">
            true
        </property>

        <mapping class="com.hibernate.lab.Product"/>

    </session-factory>
</hibernate-configuration>
```

---

[View on CodeChef](https://www.codechef.com/problems/HBPERLAB02)