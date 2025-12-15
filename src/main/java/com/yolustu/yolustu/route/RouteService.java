package com.yolustu.yolustu.route;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.yolustu.yolustu.common.PageResponse;
import com.yolustu.yolustu.dto.UserDTOMapper;
import com.yolustu.yolustu.user.User;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RouteService {

    private final RouteMapper routeMapper;
    private final RouteRepository routeRepository;

    public RouteResponse create(RouteRequest request, Authentication connectedUser) {
        User user = ((User) connectedUser.getPrincipal());
        Route route = routeMapper.toRoute(request);
        route.setUser(user);
//        route.setOwner(UserDTOMapper.fromUser(user));

        Route newRoute = routeRepository.save(route);
        newRoute.setOwner(UserDTOMapper.fromUser(user));

        return routeMapper.toRouteResponse(newRoute);
    }

    public PageResponse<RouteResponse> findRoutes(int page,
                                                  int size,
                                                  String from,
                                                  String to,
                                                  int numbOfPass,
                                                  LocalDateTime routeDate) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdDate").descending());
        LocalDateTime end = routeDate.plusDays(1);
        Page<Route> routes = routeRepository.findAllSearchedRoutes(pageable, from, to, numbOfPass, routeDate, end);
        List<RouteResponse> routeResponses = routes.stream()
                .map(routeMapper::toRouteResponse)
                .toList();
        return new PageResponse<>(
                routeResponses,
                routes.getNumber(),
                routes.getSize(),
                routes.getTotalElements(),
                routes.getTotalPages(),
                routes.isFirst(),
                routes.isLast()
        );
    }
}
