package com.springproject.service;

import com.springproject.dto.CustomerDto;
import com.springproject.dto.ResetPwdDto;

public interface CustomerService {

	public boolean resetpwd(ResetPwdDto resetPwdDto);
	
	public CustomerDto login(String email,String pwd);
	
	public boolean updateCustomer(Integer custId, CustomerDto customer);
}
