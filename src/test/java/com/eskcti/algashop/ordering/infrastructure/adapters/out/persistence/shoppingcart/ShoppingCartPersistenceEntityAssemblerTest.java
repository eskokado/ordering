package com.eskcti.algashop.ordering.infrastructure.adapters.out.persistence.shoppingcart;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.Set;
import java.util.UUID;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import com.eskcti.algashop.ordering.core.domain.model.IdGenerator;
import com.eskcti.algashop.ordering.core.domain.model.commons.Money;
import com.eskcti.algashop.ordering.core.domain.model.commons.Quantity;
import com.eskcti.algashop.ordering.core.domain.model.customer.CustomerId;
import com.eskcti.algashop.ordering.core.domain.model.product.ProductId;
import com.eskcti.algashop.ordering.core.domain.model.product.ProductName;
import com.eskcti.algashop.ordering.core.domain.model.shoppingcart.ShoppingCart;
import com.eskcti.algashop.ordering.core.domain.model.shoppingcart.ShoppingCartCreatedEvent;
import com.eskcti.algashop.ordering.core.domain.model.shoppingcart.ShoppingCartId;
import com.eskcti.algashop.ordering.core.domain.model.shoppingcart.ShoppingCartItem;
import com.eskcti.algashop.ordering.core.domain.model.shoppingcart.ShoppingCartItemId;
import com.eskcti.algashop.ordering.core.domain.model.shoppingcart.ShoppingCartTestDataBuilder;
import com.eskcti.algashop.ordering.infrastructure.adapters.out.persistence.shoppingcart.ShoppingCartItemPersistenceEntity;
import com.eskcti.algashop.ordering.infrastructure.adapters.out.persistence.shoppingcart.ShoppingCartPersistenceEntity;
import com.eskcti.algashop.ordering.infrastructure.adapters.out.persistence.shoppingcart.ShoppingCartPersistenceEntityAssembler;
import com.eskcti.algashop.ordering.infrastructure.adapters.out.persistence.customer.CustomerPersistenceEntity;
import com.eskcti.algashop.ordering.infrastructure.adapters.out.persistence.customer.CustomerPersistenceEntityRepository;
import com.eskcti.algashop.ordering.infrastructure.adapters.out.persistence.customer.CustomerPersistenceEntityTestDataBuilder;

@ExtendWith(MockitoExtension.class)
class ShoppingCartPersistenceEntityAssemblerTest {

  @Mock
  private CustomerPersistenceEntityRepository customerPersistenceEntityRepository;

  private ShoppingCartPersistenceEntityAssembler assembler;

  @BeforeEach
  void setUp() {
    assembler = new ShoppingCartPersistenceEntityAssembler(customerPersistenceEntityRepository);
  }

  @Test
  void givenShoppingCart_whenAssembleFromDomain_shouldReturnShoppingCartPersistenceEntity() {
    ShoppingCart shoppingCart = ShoppingCartTestDataBuilder.aShoppingCart().build();
    UUID customerId = shoppingCart.customerId().value();

    Mockito.lenient().when(customerPersistenceEntityRepository.getReferenceById(Mockito.any(UUID.class)))
        .thenReturn(CustomerPersistenceEntityTestDataBuilder.aCustomer().id(customerId).build());

    ShoppingCartPersistenceEntity persistenceEntity = assembler.fromDomain(shoppingCart);

    assertThat(persistenceEntity.getId()).isEqualTo(shoppingCart.id().value());
    assertThat(persistenceEntity.getCustomer().getId()).isEqualTo(customerId);
    assertThat(persistenceEntity.getTotalAmount()).isEqualTo(shoppingCart.totalAmount().value());
    assertThat(persistenceEntity.getTotalItems()).isEqualTo(shoppingCart.totalItems().value());
    assertThat(persistenceEntity.getCreatedAt()).isEqualTo(shoppingCart.createdAt());
    assertThat(persistenceEntity.getItems()).hasSize(shoppingCart.items().size());
    assertThat(persistenceEntity.getVersion()).isEqualTo(shoppingCart.version());
  }

  @Test
  void givenExistingShoppingCart_whenMerge_shouldUpdateValues() {
    ShoppingCart shoppingCart = ShoppingCartTestDataBuilder.aShoppingCart().build();
    UUID customerId = shoppingCart.customerId().value();

    Mockito.lenient().when(customerPersistenceEntityRepository.getReferenceById(Mockito.any(UUID.class)))
        .thenReturn(CustomerPersistenceEntityTestDataBuilder.aCustomer().id(customerId).build());

    ShoppingCartPersistenceEntity persistenceEntity = new ShoppingCartPersistenceEntity();
    ShoppingCartPersistenceEntity merged = assembler.merge(persistenceEntity, shoppingCart);

    assertThat(merged.getId()).isEqualTo(shoppingCart.id().value());
    assertThat(merged.getCustomer().getId()).isEqualTo(customerId);
    assertThat(merged.getTotalAmount()).isEqualTo(shoppingCart.totalAmount().value());
    assertThat(merged.getTotalItems()).isEqualTo(shoppingCart.totalItems().value());
    assertThat(merged.getCreatedAt()).isEqualTo(shoppingCart.createdAt());
    assertThat(merged.getItems()).hasSize(shoppingCart.items().size());
    assertThat(merged.getVersion()).isEqualTo(shoppingCart.version());
  }

  @Test
  void givenExistingItem_whenMerge_shouldPreserveItemVersion() {
    UUID itemId = IdGenerator.generateTimeBasedUUID();
    UUID productId = IdGenerator.generateTimeBasedUUID();

    ShoppingCartItemPersistenceEntity existingItem = ShoppingCartItemPersistenceEntity.builder()
        .id(itemId)
        .version(3L)
        .productId(productId)
        .name("Notebook")
        .price(new BigDecimal("500"))
        .quantity(2)
        .available(true)
        .totalAmount(new BigDecimal("1000"))
        .build();

    ShoppingCartPersistenceEntity persistenceEntity = new ShoppingCartPersistenceEntity();
    persistenceEntity.replaceItems(Set.of(existingItem));

    ShoppingCartId shoppingCartId = new ShoppingCartId();
    CustomerId customerId = new CustomerId();

    ShoppingCartItem domainItem = ShoppingCartItem.existing()
        .id(new ShoppingCartItemId(itemId))
        .shoppingCartId(shoppingCartId)
        .productId(new ProductId(productId))
        .productName(new ProductName("Notebook"))
        .price(new Money("600.00"))
        .quantity(new Quantity(2))
        .available(true)
        .totalAmount(new Money("1200.00"))
        .build();

    ShoppingCart shoppingCart = ShoppingCart.existing()
        .id(shoppingCartId)
        .version(0L)
        .customerId(customerId)
        .totalAmount(new Money("1200.00"))
        .totalItems(new Quantity(2))
        .createdAt(OffsetDateTime.now())
        .items(Set.of(domainItem))
        .build();

    Mockito.lenient().when(customerPersistenceEntityRepository.getReferenceById(Mockito.any(UUID.class)))
        .thenReturn(CustomerPersistenceEntityTestDataBuilder.aCustomer().id(customerId.value()).build());

    ShoppingCartPersistenceEntity merged = assembler.merge(persistenceEntity, shoppingCart);

    assertThat(merged.getItems()).singleElement().satisfies(mergedItem -> {
      assertThat(mergedItem.getId()).isEqualTo(itemId);
      assertThat(mergedItem.getVersion()).isEqualTo(3L);
      assertThat(mergedItem.getPrice()).isEqualByComparingTo("600.00");
      assertThat(mergedItem.getTotalAmount()).isEqualByComparingTo("1200.00");
    });
  }

  @Test
  void givenShoppingCartWithDomainEvents_whenMerge_shouldRegisterEvents() {    ShoppingCart shoppingCart = ShoppingCartTestDataBuilder.startShopping();
    UUID customerId = shoppingCart.customerId().value();

    Mockito.lenient().when(customerPersistenceEntityRepository.getReferenceById(Mockito.any(UUID.class)))
        .thenReturn(CustomerPersistenceEntityTestDataBuilder.aCustomer().id(customerId).build());

    ShoppingCartPersistenceEntity merged = assembler.merge(new ShoppingCartPersistenceEntity(), shoppingCart);

    assertThat(merged.getEvents())
        .hasSize(1)
        .first()
        .isInstanceOf(ShoppingCartCreatedEvent.class);
  }
}
