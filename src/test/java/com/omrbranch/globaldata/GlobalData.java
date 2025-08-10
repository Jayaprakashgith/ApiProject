package com.omrbranch.globaldata;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class GlobalData {
	
	private String StateId;
	private String CityId;
	private int statusCode;
	private String logtoken;
    private int addressId;
}


