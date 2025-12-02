package az.project.onlineshoppingprojectwithjdbc.response;

import az.project.onlineshoppingprojectwithjdbc.model.OrderItem;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
public class OrderDetails {

    private Long orderId;
    private Long userId;
    private Long addressId;

    private Double totalAmount;
    private String status;
    private LocalDateTime createdAt;

    private PaymentInfo payment;

    private List<OrderItem> items = new ArrayList<>();
}
