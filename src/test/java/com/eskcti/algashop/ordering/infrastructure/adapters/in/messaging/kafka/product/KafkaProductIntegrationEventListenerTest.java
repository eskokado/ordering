package com.eskcti.algashop.ordering.infrastructure.adapters.in.messaging.kafka.product;

import com.eskcti.algashop.ordering.core.application.product.event.ProductDelistedIntegrationEvent;
import com.eskcti.algashop.ordering.core.application.product.event.ProductListedIntegrationEvent;
import com.eskcti.algashop.ordering.core.application.product.event.ProductPriceChangedV2IntegrationEvent;
import com.eskcti.algashop.ordering.core.ports.in.shoppingcart.ForManagingShoppingCarts;
import com.eskcti.algashop.ordering.infrastructure.config.cache.ProductCacheManager;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.verifyNoMoreInteractions;

@ExtendWith(MockitoExtension.class)
class KafkaProductIntegrationEventListenerTest {

    @Mock
    private ForManagingShoppingCarts forManagingShoppingCarts;

    @Mock
    private ProductCacheManager productCacheManager;

    @InjectMocks
    private KafkaProductIntegrationEventListener listener;

    @Test
    void shouldIgnoreUnknownPayload() {
        assertThatCode(() -> listener.handle(new Object(), "some-key", "10"))
                .doesNotThrowAnyException();

        verifyNoInteractions(forManagingShoppingCarts, productCacheManager);
    }

    @Test
    void shouldHandleProductListedIntegrationEvent() {
        ProductListedIntegrationEvent event = ProductListedIntegrationEvent.builder()
                .productId(UUID.randomUUID())
                .listedAt(OffsetDateTime.now())
                .build();

        assertThatCode(() -> listener.handle(event, event.getProductId().toString()))
                .doesNotThrowAnyException();

        verify(productCacheManager).evict(event.getProductId());
        verify(forManagingShoppingCarts).changeProductAvailability(event.getProductId(), true);
        verifyNoMoreInteractions(forManagingShoppingCarts, productCacheManager);
    }

    @Test
    void shouldHandleProductDelistedIntegrationEvent() {
        ProductDelistedIntegrationEvent event = ProductDelistedIntegrationEvent.builder()
                .productId(UUID.randomUUID())
                .delistedAt(OffsetDateTime.now())
                .build();

        assertThatCode(() -> listener.handle(event, event.getProductId().toString()))
                .doesNotThrowAnyException();

        verify(productCacheManager).evict(event.getProductId());
        verify(forManagingShoppingCarts).changeProductAvailability(event.getProductId(), false);
        verifyNoMoreInteractions(forManagingShoppingCarts, productCacheManager);
    }

    @Test
    void shouldHandleProductPriceChangedV2IntegrationEvent() {
        ProductPriceChangedV2IntegrationEvent event = ProductPriceChangedV2IntegrationEvent.builder()
                .productId(UUID.randomUUID())
                .changedAt(OffsetDateTime.now())
                .oldRegularPrice(new BigDecimal("1500.00"))
                .oldSalePrice(new BigDecimal("1000.00"))
                .newRegularPrice(new BigDecimal("1600.00"))
                .newSalePrice(new BigDecimal("1100.00"))
                .build();

        assertThatCode(() -> listener.handle(event, event.getProductId().toString()))
                .doesNotThrowAnyException();

        verify(productCacheManager).evict(event.getProductId());
        verify(forManagingShoppingCarts).refreshProductPrice(event.getProductId(), event.getNewSalePrice());
        verifyNoMoreInteractions(forManagingShoppingCarts, productCacheManager);
    }
}
