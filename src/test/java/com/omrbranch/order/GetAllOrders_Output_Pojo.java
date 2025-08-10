package com.omrbranch.order;

import java.util.ArrayList;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class GetAllOrders_Output_Pojo {
	public int status;
    public String message;
    public String currency;
    public ArrayList<AllOrdersData> data;
}
