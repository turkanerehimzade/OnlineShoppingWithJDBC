package az.project.onlineshoppingprojectwithjdbc.model;

import lombok.Data;
import lombok.ToString;

@Data
@ToString
public class OrderItem {
    private Long id;
    private Long orderId;
    private Long productId;
    private int quantity;
    private double unitPrice;
}
