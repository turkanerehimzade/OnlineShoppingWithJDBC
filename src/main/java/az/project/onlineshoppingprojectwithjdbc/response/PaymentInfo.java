package az.project.onlineshoppingprojectwithjdbc.response;

import lombok.Data;

@Data
public class PaymentInfo {
    private String method;
    private String status;
}
