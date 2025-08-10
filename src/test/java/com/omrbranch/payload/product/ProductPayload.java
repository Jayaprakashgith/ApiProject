package com.omrbranch.payload.product;

import com.omrbranch.product.ProductList_Input_Pojo;

public class ProductPayload {
	public ProductList_Input_Pojo productListPayload(int category_id, String page_no) {
		ProductList_Input_Pojo productList_Input_Pojo = new ProductList_Input_Pojo(category_id, page_no);
		return productList_Input_Pojo;
	}
}
