package az.project.onlineshoppingprojectwithjdbc.model;

import lombok.Data;
import lombok.ToString;

import java.time.LocalDateTime;

@Data
@ToString
public class Order {
    private Long id;
    private Long userId;
    private Long addressId;
    private double totalAmount;
    private String status;
    private LocalDateTime createdAt;
}
