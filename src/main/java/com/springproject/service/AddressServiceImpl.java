package com.springproject.service;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.springproject.dto.AddressDto;
import com.springproject.entity.ShippingAddress;
import com.springproject.repository.ShippingAddressRepo;

@Service
public class AddressServiceImpl {
	
	@Autowired
	private ShippingAddressRepo shippingAddRepo;
	
	@Autowired   
	private ModelMapper mapper;
	
	public boolean addressregister(AddressDto addressDto) {
		
		ShippingAddress addr=mapper.map(addressDto, ShippingAddress.class);
			
		shippingAddRepo.save(addr);
		if(addr.getAddrId()!=null){
			return true;
			}
		return false;
	}
	//Reteieve address using AddressId
	public AddressDto retrieveAddressById(Integer addId){
		
		ShippingAddress address= shippingAddRepo.findByaddrId(addId);
	//	return address.stream().map(addr->mapper.map(address, AddressDto.class)).toList();
		if(address!=null) {
			return mapper.map(address, AddressDto.class);
		}
		return null;
	}
	
	public List<AddressDto> retrieveAllAddressByCustId(Integer custId){
		List<ShippingAddress> address= shippingAddRepo.findByCustomerCustomerId(custId);
		return address.stream().map(add->mapper.map(add, AddressDto.class)).toList();
	}
	// DELETE Address using addressId
	public boolean deleteAddress(Integer addId) {
		if(!shippingAddRepo.existsById(addId)) {
			return false;
		}else {
			shippingAddRepo.deleteById(addId);
			return true;
		}
	}
	// UPDATE address using addressId
	public boolean updateAddress(Integer addId, AddressDto newAddress) {
		if(!shippingAddRepo.existsById(addId)) {
			return false;
		}else {
			ShippingAddress address=	shippingAddRepo.findByaddrId(addId);
			address.setCity(newAddress.getCity());
			address.setCountry(newAddress.getCountry());
			address.setHouseNum(newAddress.getHouseNum());
			address.setStreet(newAddress.getStreet());
			address.setState(newAddress.getState());
			address.setZipcode(newAddress.getZipcode());
			shippingAddRepo.save(address);
			return true;
		}
	}
	
	
}
