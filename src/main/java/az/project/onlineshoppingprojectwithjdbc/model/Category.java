package az.project.onlineshoppingprojectwithjdbc.model;

import lombok.Data;
import lombok.ToString;

import java.time.LocalDateTime;

@Data
@ToString
public class Category {
    private Long id;
    private String name;
    private String description;
    private LocalDateTime createdAt;

}
