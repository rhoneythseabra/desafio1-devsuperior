package com.devsuperior.desafio1;

import com.devsuperior.desafio1.entities.Order;
import com.devsuperior.desafio1.services.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Desafio1DevsuperiorApplication implements CommandLineRunner {

    @Autowired
    private OrderService orderService;

    public static void main(String[] args) {
        SpringApplication.run(Desafio1DevsuperiorApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {

        Order order = new Order(1034, 150.0, 20.0);
        Order order2 = new Order(2282, 800.0, 10.0);
        Order order3 = new Order(1309, 90.0, 0.0);

        System.out.println("Exemplo 1");
        System.out.println("Pedido código " + order.getCode());
        System.out.printf("Valor total: R$ %.2f%n", orderService.total(order));
        System.out.println();

        System.out.println("Exemplo 2");
        System.out.println("Pedido código: " + order2.getCode());
        System.out.printf("Valor total: R$ %.2f%n", orderService.total(order2));
        System.out.println();

        System.out.println("Exemplo 3");
        System.out.println("Pedido código: " + order3.getCode());
        System.out.printf("Valor total: R$ %.2f%n", orderService.total(order3));
    }
}
