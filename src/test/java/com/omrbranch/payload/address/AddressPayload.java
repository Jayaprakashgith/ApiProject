package com.omrbranch.payload.address;

import com.omrbranch.address.AddUserAddress_Input_Pojo;
import com.omrbranch.address.CityList_Input_Pojo;
import com.omrbranch.address.DeleteAddress_Input_Pojo;
import com.omrbranch.address.SetAddress_Input_Pojo;
import com.omrbranch.address.UpdateUserAddress_Input_Pojo;

public class AddressPayload {
	
	public DeleteAddress_Input_Pojo deleteAddressPayload(int addressId) {
		DeleteAddress_Input_Pojo deleteAddress_Input_Pojo = new DeleteAddress_Input_Pojo(addressId);
		return deleteAddress_Input_Pojo;
	}

	public UpdateUserAddress_Input_Pojo updateAddressPayload(int address_id, String first_name, String last_name,
			String mobile, String apartment, int state, int city, int country, String zipcode, String address,
			String address_type) {
		UpdateUserAddress_Input_Pojo updateUserAddress_Input_Pojo = new UpdateUserAddress_Input_Pojo(address_id,
				first_name, last_name, mobile, apartment, state, city, country, zipcode, address, address_type);
		return updateUserAddress_Input_Pojo;
	}

	public AddUserAddress_Input_Pojo addUserAddresPayload(String first_name, String last_name, String mobile,
			String apartment, Object state, Object city, Object country, String zipcode, String address, String address_type) {
		
		AddUserAddress_Input_Pojo addUserAddress_Input_Pojo = new AddUserAddress_Input_Pojo(first_name, last_name,
				mobile, apartment, state, city, country, zipcode, address, address_type);

		return addUserAddress_Input_Pojo;

	}

	public CityList_Input_Pojo cityListPayload(String state_id) {
		CityList_Input_Pojo cityList_Input_Pojo = new CityList_Input_Pojo(state_id);
		return cityList_Input_Pojo;
	}

	public SetAddress_Input_Pojo setAddressPayload(String address_id, String cart_id) {
		SetAddress_Input_Pojo setAddress_Input_Pojo = new SetAddress_Input_Pojo(address_id, cart_id);
		return setAddress_Input_Pojo;

	}
}
