package com.yolustu.yolustu.route;

import com.yolustu.yolustu.dto.UserDTO;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RouteResponse {
    private Integer id;
    private String driverName;
    private String fromCity;
    private String toCity;
    private LocalDateTime routeDate;
    private Long numbOfPass;
    private Long price;
    private String carModel;
    private String phone;
    private String note;
    private UserDTO owner;
    private LocalDateTime createdDate;
}
