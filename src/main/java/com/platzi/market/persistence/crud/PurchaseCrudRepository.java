package com.platzi.market.persistence.crud;

import com.platzi.market.persistence.entities.Compra;
import org.springframework.data.repository.CrudRepository;

public interface PurchaseCrudRepository extends CrudRepository<Compra, Integer> {

}
