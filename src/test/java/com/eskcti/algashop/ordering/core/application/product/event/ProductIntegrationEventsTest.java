package com.eskcti.algashop.ordering.core.application.product.event;

import org.junit.jupiter.api.Test;

import java.time.OffsetDateTime;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

class ProductIntegrationEventsTest {

    @Test
    void productListedShouldExposeFieldsThroughBuilder() {
        UUID productId = UUID.randomUUID();
        OffsetDateTime listedAt = OffsetDateTime.now();

        ProductListedIntegrationEvent event = ProductListedIntegrationEvent.builder()
                .productId(productId)
                .listedAt(listedAt)
                .build();

        assertThat(event.getProductId()).isEqualTo(productId);
        assertThat(event.getListedAt()).isEqualTo(listedAt);
        assertThat(event).hasToString(event.toString());
    }

    @Test
    void productListedShouldExposeFieldsThroughSetters() {
        UUID productId = UUID.randomUUID();
        OffsetDateTime listedAt = OffsetDateTime.now();

        ProductListedIntegrationEvent event = new ProductListedIntegrationEvent();
        event.setProductId(productId);
        event.setListedAt(listedAt);

        assertThat(event.getProductId()).isEqualTo(productId);
        assertThat(event.getListedAt()).isEqualTo(listedAt);
    }

    @Test
    void productListedShouldExposeFieldsThroughAllArgsConstructor() {
        UUID productId = UUID.randomUUID();
        OffsetDateTime listedAt = OffsetDateTime.now();

        ProductListedIntegrationEvent event = new ProductListedIntegrationEvent(productId, listedAt);

        assertThat(event.getProductId()).isEqualTo(productId);
        assertThat(event.getListedAt()).isEqualTo(listedAt);
    }

    @Test
    void productDelistedShouldExposeFieldsThroughBuilder() {
        UUID productId = UUID.randomUUID();
        OffsetDateTime delistedAt = OffsetDateTime.now();

        ProductDelistedIntegrationEvent event = ProductDelistedIntegrationEvent.builder()
                .productId(productId)
                .delistedAt(delistedAt)
                .build();

        assertThat(event.getProductId()).isEqualTo(productId);
        assertThat(event.getDelistedAt()).isEqualTo(delistedAt);
        assertThat(event).hasToString(event.toString());
    }

    @Test
    void productDelistedShouldExposeFieldsThroughSetters() {
        UUID productId = UUID.randomUUID();
        OffsetDateTime delistedAt = OffsetDateTime.now();

        ProductDelistedIntegrationEvent event = new ProductDelistedIntegrationEvent();
        event.setProductId(productId);
        event.setDelistedAt(delistedAt);

        assertThat(event.getProductId()).isEqualTo(productId);
        assertThat(event.getDelistedAt()).isEqualTo(delistedAt);
    }

    @Test
    void productDelistedShouldExposeFieldsThroughAllArgsConstructor() {
        UUID productId = UUID.randomUUID();
        OffsetDateTime delistedAt = OffsetDateTime.now();

        ProductDelistedIntegrationEvent event = new ProductDelistedIntegrationEvent(productId, delistedAt);

        assertThat(event.getProductId()).isEqualTo(productId);
        assertThat(event.getDelistedAt()).isEqualTo(delistedAt);
    }
}
