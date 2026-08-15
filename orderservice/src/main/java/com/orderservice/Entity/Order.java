package com.orderservice.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "`order`")
public class Order implements Serializable {
    /*CREATE TABLE `order` (
	id BIGINT AUTO_INCREMENT PRIMARY KEY,
	total DECIMAL(10,2) NOT NULL,
	quantity BIGINT NOT NULL,
	placed_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
	customer_id BIGINT,
	event_id BIGINT,
	CONSTRAINT fk_order_customer FOREIGN KEY (customer_id) REFERENCES customer(id) ON DELETE SET NULL,
	CONSTRAINT fk_order_event FOREIGN KEY (event_id) REFERENCES event(id) ON DELETE SET NULL
); */
    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false , name = "total")
    private Double total;
    @Column(nullable = false , name = "quantity")
    private Long quantity;
    @Column(name = "customer_id")
    private Long customerId;
    @Column(name = "event_id")
    private Long eventId;
}
