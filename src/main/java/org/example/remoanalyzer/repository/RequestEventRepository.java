package org.example.remoanalyzer.repository;

import org.example.remoanalyzer.model.RequestEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface RequestEventRepository
        extends JpaRepository<RequestEvent, Long> {

    @Query("""
            SELECT r.endpoint, r.method, COUNT(r), AVG(r.latency),
                   SUM(CASE WHEN r.status >= 400 THEN 1 ELSE 0 END)
            FROM RequestEvent r
            GROUP BY r.endpoint, r.method
            """)
    List<Object[]> aggregateMetrics();

}

