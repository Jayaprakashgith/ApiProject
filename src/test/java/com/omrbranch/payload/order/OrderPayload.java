package com.omrbranch.payload.order;

import com.omrbranch.order.CancelOrder_Input_Pojo;

public class OrderPayload {
	public CancelOrder_Input_Pojo cancelOrderPayload(String order_id) {
		CancelOrder_Input_Pojo cancelOrder_Input_Pojo = new CancelOrder_Input_Pojo(order_id);
		return cancelOrder_Input_Pojo;
	}
}
