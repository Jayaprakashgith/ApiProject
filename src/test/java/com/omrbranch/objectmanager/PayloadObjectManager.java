package com.omrbranch.objectmanager;

import com.omrbranch.payload.address.AddressPayload;
import com.omrbranch.payload.cart.CartPayload;
import com.omrbranch.payload.favourites.FavouritesPayload;
import com.omrbranch.payload.order.OrderPayload;
import com.omrbranch.payload.payment.PaymentPayload;
import com.omrbranch.payload.product.ProductPayload;

public class PayloadObjectManager {
	private AddressPayload addressPayload;
	private CartPayload cartPayload;
	private FavouritesPayload favouritesPayload;
	private OrderPayload orderPayload;
	private PaymentPayload paymentPayload;
	private ProductPayload productPayload;

	public AddressPayload getAddressPayload() {
		return (addressPayload == null) ? addressPayload = new AddressPayload() : addressPayload;
	}

	public CartPayload getCartPayload() {
		return (cartPayload == null) ? cartPayload = new CartPayload() : cartPayload;
	}

	public FavouritesPayload getFavouritesPayload() {
		return (favouritesPayload == null) ? favouritesPayload = new FavouritesPayload() : favouritesPayload;
	}

	public OrderPayload getOrderPayload() {
		return (orderPayload == null) ? orderPayload = new OrderPayload() : orderPayload;
	}

	public PaymentPayload getPaymentPayload() {
		return (paymentPayload == null) ? paymentPayload = new PaymentPayload() : paymentPayload;
	}

	public ProductPayload getProductPayload() {
		return (productPayload == null) ? productPayload = new ProductPayload() : productPayload;
	}

}
