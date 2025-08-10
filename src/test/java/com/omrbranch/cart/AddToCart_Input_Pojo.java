package com.omrbranch.cart;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor

public class AddToCart_Input_Pojo {
	public String product_id;
    public String product_variation_id;
    public String type;

}
