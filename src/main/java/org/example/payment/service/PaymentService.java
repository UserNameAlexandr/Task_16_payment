package org.example.payment.service;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.apache.kafka.clients.consumer.Consumer;
import org.apache.kafka.clients.consumer.KafkaConsumer;
import org.example.payment.entity.Order;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;


@Service
public class PaymentService {

    private static final Logger log = LoggerFactory.getLogger(PaymentService.class);

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    @KafkaListener(topics = "new_orders", groupId = "group-${spring.application.name}", concurrency = "3")
    public void sendPayment(String strOrder) {
        ObjectMapper mapper = new ObjectMapper();
        Order order = mapper.readValue(strOrder, Order.class);
        order.setStatus("PAID");
        log.info("Статус изменён: {}", order);
        kafkaTemplate.send("payed_orders", mapper.writeValueAsString(order));
    }
}
