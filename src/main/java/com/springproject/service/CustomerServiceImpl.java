package com.springproject.service;

import java.util.Random;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.springproject.dto.CustomerDto;
import com.springproject.dto.ResetPwdDto;
import com.springproject.entity.Customer;
import com.springproject.repository.CustomerRepo;

@Service
public class CustomerServiceImpl {

	@Autowired
	private CustomerRepo customerRepo;
	
	
	
	@Autowired   
	private ModelMapper mapper;// mapper is used to convert from one object to another object
	
	private Random random=new Random();
	
	@Autowired   
	private EmailService emailService;
	
	public boolean resetpwd(ResetPwdDto resetPwdDto) {
		Customer customer=customerRepo.findByEmail(resetPwdDto.getEmail());
		
		if(customer!=null) {
			customer.setPwd(resetPwdDto.getNewPwd());
			customer.setPwdUpdated("YES");
			
			customerRepo.save(customer);
			return true;
		}
		
		return false;
	}
	
	public boolean register(CustomerDto customerDto) {
		
		Customer cust=mapper.map(customerDto, Customer.class);
		
		cust.setPwd(generateRandomPwd(5));
		cust.setPwdUpdated("No");
		
		customerRepo.save(cust);
		if(cust.getCustomerId()!=null){
		//	String subject="Customer Account Created";
		//	String body="Your Temporary pwd:"+cust.getPwd();
		//	return emailService.sendEmail(subject, body, customerDto.getEmail());
			return true;
			}
		return false;
	}
	
	
	/*
	 * public boolean addressregister(AddressDto addressDto) {
	 * 
	 * ShippingAddress addr=mapper.map(addressDto, ShippingAddress.class);
	 * 
	 * shippingAddRepo.save(addr); if(addr.getAddrId()!=null){ return true; } return
	 * false; }
	 */
	
	public CustomerDto login(String email, String pwd) {
		
		Customer cust=customerRepo.findByEmailAndPwd(email,pwd);
		
		if(cust!=null) {
			return mapper.map(cust, CustomerDto.class);
		}
		return null;
	}
	
private String generateRandomPwd(Integer length) {
		
		String chars="ABCDEFGHIJKLMNOPQRSTUVWXYZ123456789";
		StringBuilder buffer=new StringBuilder(length);
		
		for(int i=0;i<length;i++) {
			int randomIndex=random.nextInt(chars.length());
			char ch=chars.charAt(randomIndex);
			buffer.append(ch);
		}
		return buffer.toString();
		
	}

	public CustomerDto retrieveAllAddressByEmail(String email) {
		Customer  cust= customerRepo.findByEmail(email);
		
		if(cust!=null) {
			return mapper.map(cust, CustomerDto.class);
		}
		return null;
	}
	
	public boolean updateCustomer(Integer custId, CustomerDto customer) {
		if(!customerRepo.existsById(custId)) {
			return false;
		}else {
		Customer cust=customerRepo.findByCustomerId(custId);
		
		cust.setName(customer.getName());
		cust.setEmail(customer.getEmail());
		cust.setPhNo(customer.getPhNo());
		
		customerRepo.save(cust);
		return true;
		}
	}
}
