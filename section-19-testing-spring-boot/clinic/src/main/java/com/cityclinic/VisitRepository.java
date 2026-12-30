package com.cityclinic;

import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface VisitRepository extends JpaRepository<Visit, Long> {
    @Query("""
            select v from Visit v
            where v.doctor = :doctor
              and v.start >= :from
              and v.start < :to
            order by v.start
            """)
    List<Visit> findForDoctor(
            @Param("doctor") String doctor,
            @Param("from") LocalDateTime from,
            @Param("to") LocalDateTime to);

    @Query(value = """
            SELECT TO_CHAR(start_time, 'YYYY-MM') AS period,
                   COUNT(*) AS visits
            FROM visit
            GROUP BY TO_CHAR(start_time, 'YYYY-MM')
            ORDER BY period
            """, nativeQuery = true)
    List<MonthCount> countByMonth();
}
