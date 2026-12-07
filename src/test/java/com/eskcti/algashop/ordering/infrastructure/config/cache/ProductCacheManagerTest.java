package com.eskcti.algashop.ordering.infrastructure.config.cache;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductCacheManagerTest {

    @Mock
    private CacheManager cacheManager;

    @Mock
    private Cache cache;

    @InjectMocks
    private ProductCacheManager productCacheManager;

    @Test
    void shouldEvictProductFromCacheWhenCacheExists() {
        UUID productId = UUID.randomUUID();
        when(cacheManager.getCache(ProductCacheManager.PRODUCT_CATALOG_API_CACHE_NAME)).thenReturn(cache);

        productCacheManager.evict(productId);

        verify(cache).evictIfPresent(productId);
        verifyNoMoreInteractions(cache);
    }

    @Test
    void shouldIgnoreEvictionWhenCacheIsNotConfigured() {
        UUID productId = UUID.randomUUID();
        when(cacheManager.getCache(ProductCacheManager.PRODUCT_CATALOG_API_CACHE_NAME)).thenReturn(null);

        assertThatCode(() -> productCacheManager.evict(productId))
                .doesNotThrowAnyException();
    }
}
