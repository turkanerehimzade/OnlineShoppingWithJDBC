package az.project.onlineshoppingprojectwithjdbc.model;

import lombok.Data;
import lombok.ToString;

import java.time.LocalDateTime;

@Data
@ToString
public class Address {
    private Long id;
    private String title;
    private String country;
    private String city;
    private String street;
    private String postalCode;
    private Boolean isDefault;
    private LocalDateTime createdAt;
}
