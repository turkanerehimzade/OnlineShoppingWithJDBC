package az.project.onlineshoppingprojectwithjdbc.model;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDateTime;

@Data
@ToString
@Getter
@Setter
public class Product {
    private Long id;
    private Long categoryId;
    private String name;
    private String description;
    private double unitPrice;
    private int quantity;
}
