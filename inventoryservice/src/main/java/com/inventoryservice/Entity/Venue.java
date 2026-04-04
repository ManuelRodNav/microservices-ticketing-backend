package com.inventoryservice.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "VENUE")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Venue {

    @Id
    @Column(name = "venueid") 
    private Long id;

    @Column(name = "v_name") 
    private String name;

    @Column(name = "address")
    private String address;

    @Column(name = "total_capacity") 
    private Long total_capacity;
}
