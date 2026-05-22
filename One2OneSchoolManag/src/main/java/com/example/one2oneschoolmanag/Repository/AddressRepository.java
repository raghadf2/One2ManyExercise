package com.example.one2oneschoolmanag.Repository;

import com.example.one2oneschoolmanag.Model.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AddressRepository extends JpaRepository<Address,Integer> {
}
