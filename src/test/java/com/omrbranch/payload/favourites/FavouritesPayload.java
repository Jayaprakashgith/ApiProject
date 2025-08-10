package com.omrbranch.payload.favourites;

import com.omrbranch.favourites.ManageUserFavourite_Input_Pojo;

public class FavouritesPayload {
	public ManageUserFavourite_Input_Pojo manageUserFavouritePayload(String product_id, String product_variation_id) {
		ManageUserFavourite_Input_Pojo manageUserFavourite_Input_Pojo = new ManageUserFavourite_Input_Pojo(product_id,
				product_variation_id);
		return manageUserFavourite_Input_Pojo;
	}
}
