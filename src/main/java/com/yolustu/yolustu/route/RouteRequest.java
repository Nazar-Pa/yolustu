package com.yolustu.yolustu.route;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;

public record RouteRequest(
        String driverName,
        String fromCity,
        String toCity,
        @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'")
        LocalDateTime routeDate,
        Long numbOfSeats,
        Long price,
        String carModel,
        String phone,
        String note
) {
}
