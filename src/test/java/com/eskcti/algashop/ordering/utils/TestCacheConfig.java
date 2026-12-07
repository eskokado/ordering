package com.eskcti.algashop.ordering.utils;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.context.annotation.Bean;

import java.util.Collection;
import java.util.List;

/**
 * Fornece um {@link CacheManager} sem armazenamento para os testes de contexto completo,
 * mantendo o cache desabilitado no perfil de integração.
 */
@TestConfiguration
public class TestCacheConfig {

    @Bean
    public CacheManager cacheManager() {
        return new NoOpCacheManager();
    }

    private static final class NoOpCacheManager implements CacheManager {

        @Override
        public Cache getCache(String name) {
            return null;
        }

        @Override
        public Collection<String> getCacheNames() {
            return List.of();
        }
    }
}
