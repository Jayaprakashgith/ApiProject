package com.omrbranch.payment;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CreateOrder_Input_Pojo {
	public String payment_method;
	public String card_no;
	public String card_type;
	public String year;
	public String month;
	public String cvv;

}
