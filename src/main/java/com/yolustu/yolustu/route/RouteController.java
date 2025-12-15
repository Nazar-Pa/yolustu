package com.yolustu.yolustu.route;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.yolustu.yolustu.common.PageResponse;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;

@RestController
@RequestMapping("routes")
@RequiredArgsConstructor
@Tag(name = "Route")
public class RouteController {

    private final RouteService routeService;

    @PostMapping("/new")
    public ResponseEntity<RouteResponse> saveRoute(
            @Valid @RequestBody RouteRequest request,
            Authentication connectedUser
    ) {
        RouteResponse response = routeService.create(request, connectedUser);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<PageResponse<RouteResponse>> searchRoutes(
            @RequestParam(name = "page", defaultValue = "0", required = false) int page,
            @RequestParam(name = "size", defaultValue = "10", required = false) int size,
            @RequestParam(name = "from") String from,
            @RequestParam(name = "to") String to,
            @RequestParam(name = "numbOfPass") int numbOfPass,
            @RequestParam("routeDate")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime routeDate
    ) {
        LocalDateTime dateTime = LocalDateTime.now();
        return ResponseEntity.ok(routeService.findRoutes(
                page,
                size,
                from,
                to,
                numbOfPass,
                routeDate
        ));
    }

//    @PatchMapping("/shareable/{book-id}")
//    public ResponseEntity<Integer> updateShareableStatus(
//            @PathVariable("book-id") Integer bookId,
//            Authentication connectedUser
//    ) {
//        return ResponseEntity.ok(bookService.updateShareableStatus(bookId, connectedUser));
//    }

}
