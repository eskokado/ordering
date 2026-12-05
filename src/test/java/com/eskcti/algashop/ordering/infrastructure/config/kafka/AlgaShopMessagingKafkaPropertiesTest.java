package com.eskcti.algashop.ordering.infrastructure.config.kafka;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class AlgaShopMessagingKafkaPropertiesTest {

    @Test
    void shouldStoreProductEventTopicName() {
        AlgaShopMessagingKafkaProperties properties = new AlgaShopMessagingKafkaProperties();

        properties.setProductEventTopicName("product-catalog.product.events");

        assertThat(properties.getProductEventTopicName()).isEqualTo("product-catalog.product.events");
        assertThat(properties).hasToString(properties.toString());
    }

    @Test
    void shouldBeEqualWhenTopicNamesMatch() {
        AlgaShopMessagingKafkaProperties first = new AlgaShopMessagingKafkaProperties();
        first.setProductEventTopicName("product-catalog.product.events");

        AlgaShopMessagingKafkaProperties second = new AlgaShopMessagingKafkaProperties();
        second.setProductEventTopicName("product-catalog.product.events");

        assertThat(first).isEqualTo(second);
        assertThat(first).hasSameHashCodeAs(second);
        assertThat(first).isNotEqualTo(null);
        assertThat(first).isNotEqualTo("another-type");
    }

    @Test
    void shouldNotBeEqualWhenTopicNamesDiffer() {
        AlgaShopMessagingKafkaProperties first = new AlgaShopMessagingKafkaProperties();
        first.setProductEventTopicName("product-catalog.product.events");

        AlgaShopMessagingKafkaProperties second = new AlgaShopMessagingKafkaProperties();
        second.setProductEventTopicName("another.topic");

        assertThat(first).isNotEqualTo(second);
    }
}
