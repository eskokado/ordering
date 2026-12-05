package com.eskcti.algashop.ordering.infrastructure.adapters.in.messaging.kafka.product;

import com.eskcti.algashop.ordering.core.application.product.event.ProductDelistedIntegrationEvent;
import com.eskcti.algashop.ordering.core.application.product.event.ProductListedIntegrationEvent;
import org.junit.jupiter.api.Test;

import java.time.OffsetDateTime;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThatCode;

class KafkaProductIntegrationEventListenerTest {

    private final KafkaProductIntegrationEventListener listener =
            new KafkaProductIntegrationEventListener();

    @Test
    void shouldIgnoreUnknownPayload() {
        assertThatCode(() -> listener.handle(new Object(), "some-key", "10"))
                .doesNotThrowAnyException();
    }

    @Test
    void shouldHandleProductListedIntegrationEvent() {
        ProductListedIntegrationEvent event = ProductListedIntegrationEvent.builder()
                .productId(UUID.randomUUID())
                .listedAt(OffsetDateTime.now())
                .build();

        assertThatCode(() -> listener.handle(event, event.getProductId().toString()))
                .doesNotThrowAnyException();
    }

    @Test
    void shouldHandleProductDelistedIntegrationEvent() {
        ProductDelistedIntegrationEvent event = ProductDelistedIntegrationEvent.builder()
                .productId(UUID.randomUUID())
                .delistedAt(OffsetDateTime.now())
                .build();

        assertThatCode(() -> listener.handle(event, event.getProductId().toString()))
                .doesNotThrowAnyException();
    }
}
