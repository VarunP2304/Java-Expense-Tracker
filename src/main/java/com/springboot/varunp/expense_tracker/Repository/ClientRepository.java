package com.springboot.varunp.expense_tracker.Repository;

import com.springboot.varunp.expense_tracker.Models.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {
    //shows that Client (object) is the expected key for this interface of type Long

}
