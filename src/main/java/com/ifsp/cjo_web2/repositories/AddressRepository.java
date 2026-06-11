package com.ifsp.cjo_web2.repositories;

import com.ifsp.cjo_web2.domain.Address.Address;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface AddressRepository extends JpaRepository<Address, UUID> {
}
