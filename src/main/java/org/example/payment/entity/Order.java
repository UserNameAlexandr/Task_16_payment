package org.example.payment.entity;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class Order {
    private Long id;
    private String name;
    private String address;
    private String status;
}
