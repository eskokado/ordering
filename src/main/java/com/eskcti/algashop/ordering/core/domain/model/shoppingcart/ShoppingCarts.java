package com.eskcti.algashop.ordering.core.domain.model.shoppingcart;

import java.util.List;
import java.util.Optional;

import com.eskcti.algashop.ordering.core.domain.model.RemoveCapableRepository;
import com.eskcti.algashop.ordering.core.domain.model.customer.CustomerId;
import com.eskcti.algashop.ordering.core.domain.model.product.ProductId;

public interface ShoppingCarts extends RemoveCapableRepository<ShoppingCart, ShoppingCartId> {
  Optional<ShoppingCart> ofCustomer(CustomerId customerId);
	List<ShoppingCart> findAllContainingItem(ProductId productId);
}