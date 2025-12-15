package com.yolustu.yolustu.route;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;

public interface RouteRepository extends JpaRepository<Route, Integer>, JpaSpecificationExecutor<Route> {



    @Query("""
            SELECT route
            FROM Route route
            WHERE route.user.id != :userId
            """)
    Page<Route> findAllRoutesOfUser(Pageable pageable, Integer userId);

    @Query("""
            SELECT route
            FROM Route route
            WHERE route.routeDate >= :startDate
            AND route.routeDate < :endDate
            AND route.fromCity = :from
            AND route.toCity = :to
            AND route.numbOfPass >= :numbOfPass
            """)
    Page<Route> findAllSearchedRoutes(Pageable pageable,
                                      String from,
                                      String to,
                                      int numbOfPass,
                                      LocalDateTime startDate,
                                      LocalDateTime endDate);
}
