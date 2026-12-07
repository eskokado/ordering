package com.eskcti.algashop.ordering.core.application.product.event;

import com.eskcti.algashop.ordering.core.application.IntegrationEvent;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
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

    @Test
    void productPriceChangedShouldExposeFieldsThroughBuilder() {
        UUID productId = UUID.randomUUID();
        OffsetDateTime changedAt = OffsetDateTime.now();

        ProductPriceChangedIntegrationEvent event = ProductPriceChangedIntegrationEvent.builder()
                .productId(productId)
                .changedAt(changedAt)
                .build();

        assertThat(event.getProductId()).isEqualTo(productId);
        assertThat(event.getChangedAt()).isEqualTo(changedAt);
        assertThat(event.getAggregateId()).isEqualTo(productId.toString());
        assertThat(event).hasToString(event.toString());
    }

    @Test
    void productPriceChangedShouldExposeFieldsThroughSetters() {
        UUID productId = UUID.randomUUID();
        OffsetDateTime changedAt = OffsetDateTime.now();

        ProductPriceChangedIntegrationEvent event = new ProductPriceChangedIntegrationEvent();
        event.setProductId(productId);
        event.setChangedAt(changedAt);

        assertThat(event.getProductId()).isEqualTo(productId);
        assertThat(event.getChangedAt()).isEqualTo(changedAt);
        assertThat(event.getAggregateId()).isEqualTo(productId.toString());
    }

    @Test
    void productPriceChangedShouldExposeFieldsThroughAllArgsConstructor() {
        UUID productId = UUID.randomUUID();
        OffsetDateTime changedAt = OffsetDateTime.now();

        ProductPriceChangedIntegrationEvent event = new ProductPriceChangedIntegrationEvent(productId, changedAt);

        assertThat(event).isEqualTo(new ProductPriceChangedIntegrationEvent(productId, changedAt));
        assertThat(event).hasSameHashCodeAs(new ProductPriceChangedIntegrationEvent(productId, changedAt));
        assertThat(event).isNotEqualTo(null);
        assertThat(event).isNotEqualTo("another-type");
    }

    @Test
    void productPriceChangedV2ShouldExposeFieldsThroughBuilder() {
        UUID productId = UUID.randomUUID();
        OffsetDateTime changedAt = OffsetDateTime.now();
        BigDecimal oldRegularPrice = new BigDecimal("1500.00");
        BigDecimal oldSalePrice = new BigDecimal("1000.00");
        BigDecimal newRegularPrice = new BigDecimal("1600.00");
        BigDecimal newSalePrice = new BigDecimal("1100.00");

        ProductPriceChangedV2IntegrationEvent event = ProductPriceChangedV2IntegrationEvent.builder()
                .productId(productId)
                .changedAt(changedAt)
                .oldRegularPrice(oldRegularPrice)
                .oldSalePrice(oldSalePrice)
                .newRegularPrice(newRegularPrice)
                .newSalePrice(newSalePrice)
                .build();

        assertThat(event.getProductId()).isEqualTo(productId);
        assertThat(event.getChangedAt()).isEqualTo(changedAt);
        assertThat(event.getOldRegularPrice()).isEqualTo(oldRegularPrice);
        assertThat(event.getOldSalePrice()).isEqualTo(oldSalePrice);
        assertThat(event.getNewRegularPrice()).isEqualTo(newRegularPrice);
        assertThat(event.getNewSalePrice()).isEqualTo(newSalePrice);
        assertThat(event.getAggregateId()).isEqualTo(productId.toString());
        assertThat(event).hasToString(event.toString());
    }

    @Test
    void productPriceChangedV2ShouldExposeFieldsThroughSetters() {
        UUID productId = UUID.randomUUID();
        OffsetDateTime changedAt = OffsetDateTime.now();
        BigDecimal oldRegularPrice = new BigDecimal("1500.00");
        BigDecimal oldSalePrice = new BigDecimal("1000.00");
        BigDecimal newRegularPrice = new BigDecimal("1600.00");
        BigDecimal newSalePrice = new BigDecimal("1100.00");

        ProductPriceChangedV2IntegrationEvent event = new ProductPriceChangedV2IntegrationEvent();
        event.setProductId(productId);
        event.setChangedAt(changedAt);
        event.setOldRegularPrice(oldRegularPrice);
        event.setOldSalePrice(oldSalePrice);
        event.setNewRegularPrice(newRegularPrice);
        event.setNewSalePrice(newSalePrice);

        assertThat(event.getProductId()).isEqualTo(productId);
        assertThat(event.getChangedAt()).isEqualTo(changedAt);
        assertThat(event.getOldRegularPrice()).isEqualTo(oldRegularPrice);
        assertThat(event.getOldSalePrice()).isEqualTo(oldSalePrice);
        assertThat(event.getNewRegularPrice()).isEqualTo(newRegularPrice);
        assertThat(event.getNewSalePrice()).isEqualTo(newSalePrice);
        assertThat(event.getAggregateId()).isEqualTo(productId.toString());
    }

    @Test
    void productPriceChangedV2ShouldExposeFieldsThroughAllArgsConstructor() {
        UUID productId = UUID.randomUUID();
        OffsetDateTime changedAt = OffsetDateTime.now();
        BigDecimal oldRegularPrice = new BigDecimal("1500.00");
        BigDecimal oldSalePrice = new BigDecimal("1000.00");
        BigDecimal newRegularPrice = new BigDecimal("1600.00");
        BigDecimal newSalePrice = new BigDecimal("1100.00");

        ProductPriceChangedV2IntegrationEvent event = new ProductPriceChangedV2IntegrationEvent(
                productId, changedAt, oldRegularPrice, oldSalePrice, newRegularPrice, newSalePrice);

        assertThat(event).isEqualTo(new ProductPriceChangedV2IntegrationEvent(
                productId, changedAt, oldRegularPrice, oldSalePrice, newRegularPrice, newSalePrice));
        assertThat(event).hasSameHashCodeAs(new ProductPriceChangedV2IntegrationEvent(
                productId, changedAt, oldRegularPrice, oldSalePrice, newRegularPrice, newSalePrice));
        assertThat(event).isNotEqualTo(null);
        assertThat(event).isNotEqualTo("another-type");
    }

    @Test
    void priceChangedEventsShouldImplementIntegrationEventContract() {
        assertThat(ProductPriceChangedIntegrationEvent.builder().build())
                .isInstanceOf(IntegrationEvent.class);
        assertThat(ProductPriceChangedV2IntegrationEvent.builder().build())
                .isInstanceOf(IntegrationEvent.class);
    }
}
