package az.project.onlineshoppingprojectwithjdbc.request;

import lombok.Data;

@Data
public class CreateOrderRequest {
    private Long userId;
    private Long addressId;
    private String paymentMethod;
}
