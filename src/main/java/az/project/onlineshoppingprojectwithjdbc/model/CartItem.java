package az.project.onlineshoppingprojectwithjdbc.model;

import lombok.Data;
import lombok.ToString;

@Data
@ToString
public class CartItem {
    private Long id;
    private Long cartId;
    private Long productId;
    private int quantity;
    private double unitPrice;
}
