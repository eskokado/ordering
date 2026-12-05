package com.eskcti.algashop.ordering.infrastructure.config.kafka;

import com.eskcti.algashop.ordering.core.application.product.event.ProductDelistedIntegrationEvent;
import com.eskcti.algashop.ordering.core.application.product.event.ProductListedIntegrationEvent;
import org.apache.kafka.common.header.Headers;
import org.apache.kafka.common.header.internals.RecordHeader;
import org.apache.kafka.common.header.internals.RecordHeaders;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JavaType;
import tools.jackson.databind.node.ObjectNode;

import java.nio.charset.StandardCharsets;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class KafkaConsumerTypeIdIdentifierTest {

    private static final String LISTED_TYPE_ID = "ProductCatalog.ProductListedIntegrationEvent";
    private static final String DELISTED_TYPE_ID = "ProductCatalog.ProductDelistedIntegrationEvent";

    private static final String TYPE_MAPPINGS = String.join(",",
            LISTED_TYPE_ID + ":" + ProductListedIntegrationEvent.class.getName(),
            DELISTED_TYPE_ID + ":" + ProductDelistedIntegrationEvent.class.getName());

    @Test
    void shouldResolveMappedTypeByTypeIdHeader() {
        KafkaConsumerTypeIdIdentifier identifier = new KafkaConsumerTypeIdIdentifier(TYPE_MAPPINGS);

        JavaType javaType = identifier.readTypeByHeader(headersWithTypeId(LISTED_TYPE_ID));

        assertThat(javaType.getRawClass()).isEqualTo(ProductListedIntegrationEvent.class);
    }

    @Test
    void shouldResolveAnotherMappedTypeByTypeIdHeader() {
        KafkaConsumerTypeIdIdentifier identifier = new KafkaConsumerTypeIdIdentifier(TYPE_MAPPINGS);

        JavaType javaType = identifier.readTypeByHeader(headersWithTypeId(DELISTED_TYPE_ID));

        assertThat(javaType.getRawClass()).isEqualTo(ProductDelistedIntegrationEvent.class);
    }

    @Test
    void shouldUseGenericTypeWhenHeadersAreNull() {
        KafkaConsumerTypeIdIdentifier identifier = new KafkaConsumerTypeIdIdentifier(TYPE_MAPPINGS);

        JavaType javaType = identifier.readTypeByHeader(null);

        assertThat(javaType.getRawClass()).isEqualTo(ObjectNode.class);
    }

    @Test
    void shouldUseGenericTypeWhenTypeIdHeaderIsMissing() {
        KafkaConsumerTypeIdIdentifier identifier = new KafkaConsumerTypeIdIdentifier(TYPE_MAPPINGS);

        JavaType javaType = identifier.readTypeByHeader(new RecordHeaders());

        assertThat(javaType.getRawClass()).isEqualTo(ObjectNode.class);
    }

    @Test
    void shouldUseGenericTypeWhenTypeIdHeaderIsUnknown() {
        KafkaConsumerTypeIdIdentifier identifier = new KafkaConsumerTypeIdIdentifier(TYPE_MAPPINGS);

        JavaType javaType = identifier.readTypeByHeader(headersWithTypeId("Unknown.Type"));

        assertThat(javaType.getRawClass()).isEqualTo(ObjectNode.class);
    }

    @Test
    void shouldResolveTypeThroughStaticEntryPoint() {
        new KafkaConsumerTypeIdIdentifier(TYPE_MAPPINGS);

        JavaType javaType = KafkaConsumerTypeIdIdentifier.readType(
                new byte[0], headersWithTypeId(LISTED_TYPE_ID));

        assertThat(javaType.getRawClass()).isEqualTo(ProductListedIntegrationEvent.class);
    }

    @Test
    void shouldTrimMappingEntries() {
        String mappings = " " + LISTED_TYPE_ID + " : " + ProductListedIntegrationEvent.class.getName() + " ";
        KafkaConsumerTypeIdIdentifier identifier = new KafkaConsumerTypeIdIdentifier(mappings);

        JavaType javaType = identifier.readTypeByHeader(headersWithTypeId(LISTED_TYPE_ID));

        assertThat(javaType.getRawClass()).isEqualTo(ProductListedIntegrationEvent.class);
    }

    @Test
    void shouldRejectMappingEntryWithoutColonSeparator() {
        assertThatThrownBy(() -> new KafkaConsumerTypeIdIdentifier("invalid-mapping"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("exactly one ':'");
    }

    @Test
    void shouldRejectMappingEntryWithUnknownClass() {
        assertThatThrownBy(() -> new KafkaConsumerTypeIdIdentifier("Key:com.example.DoesNotExist"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Failed to load");
    }

    private Headers headersWithTypeId(String typeId) {
        RecordHeaders headers = new RecordHeaders();
        headers.add(new RecordHeader("__TypeId__", typeId.getBytes(StandardCharsets.UTF_8)));
        return headers;
    }
}
