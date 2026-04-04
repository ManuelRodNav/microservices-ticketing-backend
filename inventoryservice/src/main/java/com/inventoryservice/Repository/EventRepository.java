package com.inventoryservice.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.inventoryservice.Entity.Event;
import com.inventoryservice.Entity.Venue;
@Repository
public interface EventRepository  extends JpaRepository<Event,Long>{
    
    
}
