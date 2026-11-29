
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