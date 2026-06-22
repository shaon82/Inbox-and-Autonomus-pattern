package com.shaon.autofire.inbox;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InboxRepository extends JpaRepository<InboxEvent, String> {


  List<InboxEvent> findByStatus(String status);

}
