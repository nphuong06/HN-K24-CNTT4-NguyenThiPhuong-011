package org.example.hnk24cntt4nguyenthiphuong011.service;

import org.example.hnk24cntt4nguyenthiphuong011.dto.BookPatchRequest;
import org.example.hnk24cntt4nguyenthiphuong011.dto.BookRequest;
import org.example.hnk24cntt4nguyenthiphuong011.dto.BookResponse;
import org.springframework.data.domain.Page;

public interface BookService {

    BookResponse create(BookRequest request);

    Page<BookResponse> getAll(String keyword, int page, int size);

    BookResponse update(Long id, BookRequest request);

    BookResponse patch(Long id, BookPatchRequest request);

    void delete(Long id);
}
