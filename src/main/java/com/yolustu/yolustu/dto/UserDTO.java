package com.yolustu.yolustu.dto;

import jakarta.persistence.Embeddable;
import lombok.Data;

@Data
@Embeddable
public class UserDTO {
    private String name;
    private String profilePhoto;
}
