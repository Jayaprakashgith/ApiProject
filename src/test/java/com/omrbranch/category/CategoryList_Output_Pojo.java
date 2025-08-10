package com.omrbranch.category;

import java.util.ArrayList;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CategoryList_Output_Pojo {
	public int status;
    public String message;
    public ArrayList<CategoryList> data;

}
