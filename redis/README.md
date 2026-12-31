1. @Transactional - Ensures that multiple database operations execute as one transaction. Either all succeed or all are rolled back if something fails.
2. @Cacheable - Stores a method's return value in Redis. On subsequent calls with the same key, Spring returns cached data instead of executing the method again.
3. @CacheEvict - Removes data from the cache when it becomes outdated.
4. @Caching - Allows you to apply multiple caching operations to a single method.
5. @RedisHash - Used in Spring Data Redis to map a Java class to a Redis Hash structure.