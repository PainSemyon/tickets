package org.example.tickets.repository;

import org.example.tickets.domain.Ticket;
import org.example.tickets.dto.MinTimeDto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface TicketsRepository extends JpaRepository<Ticket, UUID> {

    @Query(value = """
            select carrier, cast(min(timestampdiff('MINUTE', departure, arrival)) as integer) as min_time
            from tickets
            where (origin_name = :city1 and destination_name = :city2) or (origin_name = :city2 and destination_name = :city1)
            group by carrier
    """, nativeQuery = true)
    List<MinTimeDto> getMinTimeByCarrier(@Param("city1") String city1, @Param("city2") String city2);

    @Query(value = """
            with prices as (select price from tickets where (origin_name = :city1 and destination_name = :city2) or (origin_name = :city2 and destination_name = :city1))
            select cast(avg(price) - percentile_cont(0.5) within group (order by price) as real) as diff from prices
    """, nativeQuery = true)
    Double getDiffBetweenAverageAndMedian(@Param("city1") String city1, @Param("city2") String city2);
}
