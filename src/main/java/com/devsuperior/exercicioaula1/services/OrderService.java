package com.devsuperior.exercicioaula1.services;

import com.devsuperior.exercicioaula1.entities.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    @Autowired
    ShipmentService shipmentService;

    public OrderService(ShipmentService shipmentService) {
        this.shipmentService = shipmentService;
    }

    public double Total(Order order) {
        return order.getBasic() - (order.getBasic()*(order.getDiscount()/100))
                + shipmentService.Shipment(order.getBasic());
    }
}
