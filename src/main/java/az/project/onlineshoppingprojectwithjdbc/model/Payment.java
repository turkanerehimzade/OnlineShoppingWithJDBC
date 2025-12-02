package az.project.onlineshoppingprojectwithjdbc.model;

import lombok.Data;
import lombok.ToString;

import java.time.LocalDateTime;

@Data
@ToString
public class Payment {
    private Long id;
    private Long orderId;
    private double amount;
    private String method;
    private String status;
    private LocalDateTime paidAt;
}
