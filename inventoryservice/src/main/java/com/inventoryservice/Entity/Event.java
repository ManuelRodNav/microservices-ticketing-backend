package com.inventoryservice.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "EVENT")
public class Event {

    @Id
    @Column(name = "id") 
    private Long id;

    @Column(name = "e_name") 
    private String name;

    @Column(name = "TOTALCAPACITY") 
    private long totalcapacity;

    @Column(name = "LEFTCAPACITY") 
    private long leftcapacity;
    @ManyToOne
    @JoinColumn(name = "venue_id")
    private Venue venue;
    @Column(name = "ticket_price")
    private double ticketprice;
}