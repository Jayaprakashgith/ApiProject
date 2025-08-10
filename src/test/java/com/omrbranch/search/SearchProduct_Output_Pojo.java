package com.omrbranch.search;

import java.util.ArrayList;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SearchProduct_Output_Pojo {
	 public int status;
	    public String message;
	    public ArrayList<Datum> data;
	    public String currency;
}
