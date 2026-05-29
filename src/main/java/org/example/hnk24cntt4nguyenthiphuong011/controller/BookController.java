package org.example.hnk24cntt4nguyenthiphuong011.controller;

import lombok.RequiredArgsConstructor;
import org.example.hnk24cntt4nguyenthiphuong011.dto.BookPatchRequest;
import org.example.hnk24cntt4nguyenthiphuong011.dto.BookRequest;
import org.example.hnk24cntt4nguyenthiphuong011.dto.BookResponse;
import org.example.hnk24cntt4nguyenthiphuong011.service.BookService;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService service;

    @PostMapping
    public BookResponse create(@Valid @RequestBody BookRequest request) {
        return service.create(request);
    }

    @GetMapping
    public Page<BookResponse> getAll(
            @RequestParam(defaultValue = "") String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size
    ) {
        return service.getAll(keyword, page, size);
    }

    @PutMapping("/{id}")
    public BookResponse update(
            @PathVariable Long id,
            @Valid @RequestBody BookRequest request
    ) {
        return service.update(id, request);
    }

    @PatchMapping("/{id}")
    public BookResponse patch(
            @PathVariable Long id,
            @RequestBody BookPatchRequest request
    ) {
        return service.patch(id, request);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {

        service.delete(id);

        return "Delete success";
    }
}