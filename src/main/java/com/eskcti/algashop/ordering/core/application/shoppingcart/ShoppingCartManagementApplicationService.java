package com.eskcti.algashop.ordering.core.application.shoppingcart;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.eskcti.algashop.ordering.core.ports.in.shoppingcart.ForManagingShoppingCarts;
import com.eskcti.algashop.ordering.core.ports.in.shoppingcart.ShoppingCartItemInput;
import com.eskcti.algashop.ordering.core.domain.model.commons.Money;
import com.eskcti.algashop.ordering.core.domain.model.commons.Quantity;
import com.eskcti.algashop.ordering.core.domain.model.customer.CustomerId;
import com.eskcti.algashop.ordering.core.domain.model.product.Product;
import com.eskcti.algashop.ordering.core.domain.model.product.ProductCatalogService;
import com.eskcti.algashop.ordering.core.domain.model.product.ProductId;
import com.eskcti.algashop.ordering.core.domain.model.product.ProductNotFoundException;
import com.eskcti.algashop.ordering.core.domain.model.shoppingcart.ShoppingCart;
import com.eskcti.algashop.ordering.core.domain.model.shoppingcart.ShoppingCartId;
import com.eskcti.algashop.ordering.core.domain.model.shoppingcart.ShoppingCartItemId;
import com.eskcti.algashop.ordering.core.domain.model.shoppingcart.ShoppingCartNotFoundException;
import com.eskcti.algashop.ordering.core.domain.model.shoppingcart.ShoppingCarts;
import com.eskcti.algashop.ordering.core.domain.model.shoppingcart.ShoppingService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ShoppingCartManagementApplicationService implements ForManagingShoppingCarts {

  private final ShoppingCarts shoppingCarts;
  private final ProductCatalogService productCatalogService;
  private final ShoppingService shoppingService;

  @Transactional
  public void addItem(ShoppingCartItemInput input) {
    Objects.requireNonNull(input);
    ShoppingCartId shoppingCartId = new ShoppingCartId(input.getShoppingCartId());
    ProductId productId = new ProductId(input.getProductId());

    ShoppingCart shoppingCart = shoppingCarts.ofId(shoppingCartId)
        .orElseThrow(() -> new ShoppingCartNotFoundException(shoppingCartId.value()));

    Product product = productCatalogService.ofId(productId)
        .orElseThrow(() -> new ProductNotFoundException(productId));

    shoppingCart.addItem(product, new Quantity(input.getQuantity()));

    shoppingCarts.add(shoppingCart);
  }

  @Transactional
  public UUID createNew(UUID rawCustomerId) {
    Objects.requireNonNull(rawCustomerId);
    ShoppingCart shoppingCart = shoppingService.startShopping(new CustomerId(rawCustomerId));
    shoppingCarts.add(shoppingCart);
    return shoppingCart.id().value();
  }

  @Transactional
  public void removeItem(UUID rawShoppingCartId, UUID rawShoppingCartItemId) {
    Objects.requireNonNull(rawShoppingCartId);
    Objects.requireNonNull(rawShoppingCartItemId);
    ShoppingCartId shoppingCartId = new ShoppingCartId(rawShoppingCartId);
    ShoppingCart shoppingCart = shoppingCarts.ofId(shoppingCartId)
        .orElseThrow(() -> new ShoppingCartNotFoundException(shoppingCartId.value()));
    shoppingCart.removeItem(new ShoppingCartItemId(rawShoppingCartItemId));
    shoppingCarts.add(shoppingCart);
  }

  @Transactional
  public void empty(UUID rawShoppingCartId) {
    Objects.requireNonNull(rawShoppingCartId);
    ShoppingCartId shoppingCartId = new ShoppingCartId(rawShoppingCartId);
    ShoppingCart shoppingCart = shoppingCarts.ofId(shoppingCartId)
        .orElseThrow(() -> new ShoppingCartNotFoundException(shoppingCartId.value()));
    shoppingCart.empty();
    shoppingCarts.add(shoppingCart);
  }

  @Transactional
  public void delete(UUID rawShoppingCartId) {
    Objects.requireNonNull(rawShoppingCartId);
    ShoppingCartId shoppingCartId = new ShoppingCartId(rawShoppingCartId);
    ShoppingCart shoppingCart = shoppingCarts.ofId(shoppingCartId)
        .orElseThrow(() -> new ShoppingCartNotFoundException(shoppingCartId.value()));
    shoppingCarts.remove(shoppingCart);
  }

	@Override
	public void changeProductAvailability(UUID productId, boolean available) {
		List<ShoppingCart> affectedShoppingCarts = shoppingCarts.findAllContainingItem(new ProductId(productId));

		if (affectedShoppingCarts.isEmpty()) {
			return;
		}

		affectedShoppingCarts.forEach(shoppingCart -> {
			shoppingCart.changeItemAvailability(new ProductId(productId), available);
			shoppingCarts.add(shoppingCart);
		});
	}

	@Override
	public void refreshProductPrice(UUID productId, BigDecimal price) {
		ProductId domainProductId = new ProductId(productId);
		List<ShoppingCart> affectedShoppingCarts = shoppingCarts.findAllContainingItem(domainProductId);

		if (affectedShoppingCarts.isEmpty()) {
			return;
		}

		affectedShoppingCarts.forEach(shoppingCart -> {
			shoppingCart.changeItemPrice(domainProductId, new Money(price));
			shoppingCarts.add(shoppingCart);
		});
	}

}