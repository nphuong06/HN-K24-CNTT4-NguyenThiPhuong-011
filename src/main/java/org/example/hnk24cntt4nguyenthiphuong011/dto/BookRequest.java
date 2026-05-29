package org.example.hnk24cntt4nguyenthiphuong011.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class BookRequest {

    @NotBlank(message = "Title không được để trống")
    private String title;

    @NotBlank(message = "Author không được để trống")
    private String author;

    @Positive(message = "Price phải lớn hơn 0")
    private Double price;
}