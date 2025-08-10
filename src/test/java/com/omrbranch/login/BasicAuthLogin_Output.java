package com.omrbranch.login;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BasicAuthLogin_Output {
	public int status;
    public String message;
    public Datum data;
    public String refer_msg;
    public int cart_count;
    public String role;
}
