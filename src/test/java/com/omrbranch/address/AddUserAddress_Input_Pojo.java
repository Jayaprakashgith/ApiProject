package com.omrbranch.address;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddUserAddress_Input_Pojo {
	public String first_name;
	public String last_name;
	public String mobile;
	public String apartment;
	public Object state;
	public Object city;
	public Object country;
	public String zipcode;
	public String address;
	public String address_type;
}
