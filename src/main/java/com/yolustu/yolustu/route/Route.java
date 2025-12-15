package com.yolustu.yolustu.route;

import com.yolustu.yolustu.dto.UserDTO;
import com.yolustu.yolustu.user.User;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Entity
@EntityListeners(AuditingEntityListener.class)
public class Route {

    @Id
    @GeneratedValue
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

    @ManyToOne
    @JoinColumn(name = "owner_id")
    private User user;

    @Embedded
    private UserDTO owner;

    @CreatedDate
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdDate;

//    @LastModifiedDate
//    @Column(insertable = false)
//    private LocalDateTime lastModifiedDate;
}
