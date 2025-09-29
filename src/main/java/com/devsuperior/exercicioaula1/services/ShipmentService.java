package com.devsuperior.exercicioaula1.services;

import org.springframework.stereotype.Service;

@Service
public class ShipmentService {

    public double Shipment(double basic) {
        double shipment = 0.0;
        if (basic < 100) {
            shipment = 20.00;
        } else if (basic < 200){
                shipment = 12.00;
            }
            else{
                shipment = 0;
            }
        return shipment;
    }
}
