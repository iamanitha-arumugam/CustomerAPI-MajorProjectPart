package com.springproject.dto;

import lombok.Data;

@Data
public class CustomerDto {

	private Integer customerId;
	private String name;
	private String email;
	private String pwd;
	
	private Long phNo;
	
	private String pwdUpdated;
}
