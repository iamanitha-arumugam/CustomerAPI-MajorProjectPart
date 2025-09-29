package com.springproject.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.springproject.dto.AddressDto;
import com.springproject.dto.ApiResponse;
import com.springproject.dto.CustomerDto;
import com.springproject.dto.ResetPwdDto;
import com.springproject.entity.ShippingAddress;
import com.springproject.service.AddressServiceImpl;
import com.springproject.service.CustomerServiceImpl;

@RestController
@RequestMapping("/api/customer")
public class CustomerRestController {
	
	@Autowired
	private CustomerServiceImpl customerService;
	
	@Autowired
	private AddressServiceImpl addressService;
	
	@PostMapping("/register")
	public ResponseEntity<ApiResponse<String>> customerRegister(@RequestBody CustomerDto custDto){
		
		ApiResponse<String> response=new ApiResponse<>();
		
		boolean isRegistered=customerService.register(custDto);
	
		
		if(isRegistered) {
			response.setStatus(200);
			response.setMessage("Registeration Successfull");
			response.setData("SUCCESS");
			return new ResponseEntity<>(response,HttpStatus.OK);
		}else {
			response.setStatus(500);
			response.setMessage("Failed to Resistered");
			response.setData("FAILED");
			return new ResponseEntity<>(response,HttpStatus.INTERNAL_SERVER_ERROR);
		}
		
	}
	
	@PostMapping("/login")
	public ResponseEntity<ApiResponse<CustomerDto>> login(@RequestBody CustomerDto custDto){
		ApiResponse<CustomerDto> response=new ApiResponse<>();
		CustomerDto cust=customerService.login(custDto.getEmail(),custDto.getPwd());
		
		if(cust!=null) {
			response.setStatus(200);
			response.setMessage("Login Success");
			response.setData(cust);
			return new ResponseEntity<>(response,HttpStatus.OK);
		}else {
			response.setStatus(400);
			response.setMessage("Invalid Credentials");
			response.setData(null);
			return new ResponseEntity<>(response,HttpStatus.UNAUTHORIZED);
		}
	}

	//Reset Pwd
	@PostMapping("/resetpwd")
	public ResponseEntity<ApiResponse<String>> resetPassword(@RequestBody ResetPwdDto resetPwdDto){
		
		ApiResponse<String> response=new ApiResponse<>();
		boolean isPwdUpdated=customerService.resetpwd(resetPwdDto);
		
		if(isPwdUpdated) {
			response.setStatus(200);
			response.setMessage("Pwd Updated Successfully");
			response.setData("SUCCESS");
			return new ResponseEntity<>(response,HttpStatus.OK);
		}else {
			response.setStatus(400);
			response.setMessage("Record Not Found");
			response.setData("FAILED");
			return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
		}
	}
	
	//Save Customer Address
	@PostMapping("/address")
	public ResponseEntity<ApiResponse<String>> addressRegister(@RequestBody AddressDto addrDto){
		
		ApiResponse<String> response=new ApiResponse<>();
		
		boolean isRegistered=addressService.addressregister(addrDto);
	
		
		if(isRegistered) {
			response.setStatus(200);
			response.setMessage("Address Registeration Successfull");
			response.setData("SUCCESS");
			return new ResponseEntity<>(response,HttpStatus.OK);
		}else {
			response.setStatus(500);
			response.setMessage("Failed to Resistered");
			response.setData("FAILED");
			return new ResponseEntity<>(response,HttpStatus.INTERNAL_SERVER_ERROR);
		}
		
	}
	
	//Retrieve Address Using Address ID
	@GetMapping("/address/{address_id}")
	public ResponseEntity<ApiResponse<AddressDto>> retrieveAddressById(@PathVariable("address_id") Integer addId){
		
		ApiResponse<AddressDto> response=new ApiResponse<>();
		
		AddressDto addressDto=addressService.retrieveAddressById(addId);
	
		
		if(addressDto!=null) {
			response.setStatus(200);
			response.setMessage("Address Fetched Sucessfully");
			response.setData(addressDto);
			return new ResponseEntity<>(response,HttpStatus.OK);
			
		}else {
			response.setStatus(500);
			response.setMessage("No Address Found");
			response.setData(null);
			return new ResponseEntity<>(response,HttpStatus.INTERNAL_SERVER_ERROR);
		}
		
	}
	//Retrieve All addresses of customer using customer id
	@GetMapping("/alladdress/{customer_id}")
	public ResponseEntity<ApiResponse<List<AddressDto>>> retrieveAllCustomerById(@PathVariable("customer_id") Integer custId){
		
		ApiResponse<List<AddressDto>> response=new ApiResponse<>();
		
		List<AddressDto> addressDto=addressService.retrieveAllAddressByCustId(custId);
		System.out.println("addressDto"+addressDto);
		if(addressDto.isEmpty()) {
			response.setStatus(500);
			response.setMessage("No Address Found");
			response.setData(null);
			return new ResponseEntity<>(response,HttpStatus.INTERNAL_SERVER_ERROR);
		}else {
			response.setStatus(200);
			response.setMessage("Fetched Address using customerId Successfully");
			response.setData(addressDto);
			return new ResponseEntity<>(response,HttpStatus.OK);
		}
		
	}
	
	// Retrieve Customer Using Email
	@GetMapping("/getcustomerbyemail/{email}")
	public ResponseEntity<ApiResponse<CustomerDto>> retrieveCustomerByEmail(@PathVariable("email") String email){
		
		ApiResponse<CustomerDto> response=new ApiResponse<>();
		CustomerDto customerDto=customerService.retrieveAllAddressByEmail(email);
		
		if(customerDto!=null) {
			response.setStatus(200);
			response.setMessage("Fetched Customer Details using EmailId");
			response.setData(customerDto);
			return new ResponseEntity<>(response,HttpStatus.OK);
		}else {			
			response.setStatus(500);
			response.setMessage("No Customer Details using EmailId");
			response.setData(null);
			return new ResponseEntity<>(response,HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@DeleteMapping("/deleteaddress/{address_id}")
	public ResponseEntity<ApiResponse<String>> deleteAddressById(@PathVariable("address_id") Integer addId){
		
		ApiResponse<String> response=new ApiResponse<>();
		
        boolean isDeleted=addressService.deleteAddress(addId);
	
		
		if(isDeleted) {
			response.setStatus(200);
			response.setMessage("Address Deleted Successfully");
			response.setData("SUCCESS");
			return new ResponseEntity<>(response,HttpStatus.OK);
		}else {
			response.setStatus(500);
			response.setMessage("Failed to Delete");
			response.setData("FAILED");
			return new ResponseEntity<>(response,HttpStatus.INTERNAL_SERVER_ERROR);
		}
		
	}
	
	// Update Address using addressId
	@PutMapping("/updateaddress/{address_id}")
	public ResponseEntity<ApiResponse<String>> updateAddressById(@PathVariable("address_id") Integer addId,@RequestBody AddressDto newAddress){
		
		ApiResponse<String> response=new ApiResponse<>();
		
		boolean isUpdated=addressService.updateAddress(addId,newAddress);
		
		if(isUpdated) {
			response.setStatus(200);
			response.setMessage("Address Updated Successfully");
			response.setData("SUCCESS");
			return new ResponseEntity<>(response,HttpStatus.OK);
		}else {
			response.setStatus(500);
			response.setMessage("Failed to Update");
			response.setData("FAILED");
			return new ResponseEntity<>(response,HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	//Update Customer Details using cutId
	@PutMapping("/updatecustomer/{customer_id}")
	public ResponseEntity<ApiResponse<String>> updateCustomerById(@PathVariable("customer_id") Integer addId,@RequestBody CustomerDto customer){
		
		ApiResponse<String> response=new ApiResponse<>();
		
		boolean isUpdated=customerService.updateCustomer(addId,customer);
		
		if(isUpdated) {
			response.setStatus(200);
			response.setMessage("Customer Updated Successfully");
			response.setData("SUCCESS");
			return new ResponseEntity<>(response,HttpStatus.OK);
		}else {
			response.setStatus(500);
			response.setMessage("Failed to Update");
			response.setData("FAILED");
			return new ResponseEntity<>(response,HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
}
