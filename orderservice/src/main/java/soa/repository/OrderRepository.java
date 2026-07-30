package soa.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import soa.model.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {

}
