package com.yolustu.yolustu.route;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class RouteMapper {

    public Route toRoute(RouteRequest request) {
        return Route.builder()
                .driverName(request.driverName())
                .fromCity(request.fromCity())
                .toCity(request.toCity())
                .routeDate(request.routeDate())
                .numbOfPass(request.numbOfSeats())
                .price(request.price())
                .phone(request.phone())
                .note(request.note())
                .createdDate(LocalDateTime.now())
                .carModel(request.carModel())
                .build();
    }

    public RouteResponse toRouteResponse(Route route) {
        return RouteResponse.builder()
                .id(route.getId())
                .driverName(route.getDriverName())
                .fromCity(route.getFromCity())
                .toCity(route.getToCity())
                .routeDate(route.getRouteDate())
                .numbOfPass(route.getNumbOfPass())
                .price(route.getPrice())
                .phone(route.getPhone())
                .note(route.getNote())
                .createdDate(route.getCreatedDate())
                .carModel(route.getCarModel())
                .owner(route.getOwner())
                .build();
    }
}
