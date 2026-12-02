package com.alpha.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.alpha.entity.Address;

public interface AddressRepository extends JpaRepository<Address, Long>{

}
