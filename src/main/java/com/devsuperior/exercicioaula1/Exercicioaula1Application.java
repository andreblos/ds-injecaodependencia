package com.devsuperior.exercicioaula1;

import com.devsuperior.exercicioaula1.entities.Order;
import com.devsuperior.exercicioaula1.services.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Exercicioaula1Application implements CommandLineRunner {

    @Autowired
    OrderService orderService;

    public static void main(String[] args) {
        org.springframework.boot.SpringApplication.run(Exercicioaula1Application.class, args);


    }

    @Override
    public void run(String... args) throws Exception {
        Order order1 = new Order(1034, 150.00,20.00);
        System.out.println(orderService.Total(order1));

        Order order2 = new Order(2282, 800.00,10.00);
        System.out.println(orderService.Total(order2));

        Order order3 = new Order(1309, 95.90,0.0);
        System.out.println(orderService.Total(order3));
    }
}
