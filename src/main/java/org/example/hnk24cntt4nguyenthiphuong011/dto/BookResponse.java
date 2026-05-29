package org.example.hnk24cntt4nguyenthiphuong011.dto;

import com.example.library.entity.BookStatus;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BookResponse {

    private Long id;

    private String title;

    private String author;

    private Double price;

    private BookStatus status;
}