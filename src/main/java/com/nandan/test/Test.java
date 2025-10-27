package com.nandan.test;

import com.nandan.dto.UserDTO;

public class Test {
public static void main(String[] args) {
	UserDTO u = new UserDTO();
	u.setUserId(101);
	u.setUserName("nandan");
	
	
	System.out.println(u.getUserId());
	System.out.println(u.getUserName());
}
}
