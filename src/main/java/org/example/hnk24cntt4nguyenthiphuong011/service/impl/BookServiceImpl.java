package org.example.hnk24cntt4nguyenthiphuong011.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.hnk24cntt4nguyenthiphuong011.dto.BookPatchRequest;
import org.example.hnk24cntt4nguyenthiphuong011.dto.BookRequest;
import org.example.hnk24cntt4nguyenthiphuong011.dto.BookResponse;
import org.example.hnk24cntt4nguyenthiphuong011.entity.Book;
import org.example.hnk24cntt4nguyenthiphuong011.entity.BookStatus;
import org.example.hnk24cntt4nguyenthiphuong011.exception.ResourceNotFoundException;
import org.example.hnk24cntt4nguyenthiphuong011.reponsitory.BookRepository;
import org.example.hnk24cntt4nguyenthiphuong011.service.BookService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {

    private final BookRepository repository;

    @Override
    public BookResponse create(BookRequest request) {

        Book book = Book.builder()
                .title(request.getTitle())
                .author(request.getAuthor())
                .price(request.getPrice())
                .status(BookStatus.AVAILABLE)
                .isDeleted(false)
                .build();

        repository.save(book);

        return mapToResponse(book);
    }

    @Override
    public Page<BookResponse> getAll(String keyword, int page, int size) {

        Pageable pageable = PageRequest.of(page, size);

        Page<Book> books =
                repository.findByIsDeletedFalseAndTitleContainingIgnoreCaseOrAuthorContainingIgnoreCase(
                        keyword,
                        keyword,
                        pageable
                );

        return books.map(this::mapToResponse);
    }

    @Override
    public BookResponse update(Long id, BookRequest request) {

        Book book = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found"));

        book.setTitle(request.getTitle());
        book.setAuthor(request.getAuthor());
        book.setPrice(request.getPrice());

        repository.save(book);

        return mapToResponse(book);
    }

    @Override
    public BookResponse patch(Long id, BookPatchRequest request) {

        Book book = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found"));

        if (request.getTitle() != null) {
            book.setTitle(request.getTitle());
        }

        if (request.getAuthor() != null) {
            book.setAuthor(request.getAuthor());
        }

        if (request.getPrice() != null) {
            book.setPrice(request.getPrice());
        }

        repository.save(book);

        return mapToResponse(book);
    }

    @Override
    public void delete(Long id) {

        Book book = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found"));

        book.setIsDeleted(true);

        repository.save(book);
    }

    private BookResponse mapToResponse(Book book) {

        return BookResponse.builder()
                .id(book.getId())
                .title(book.getTitle())
                .author(book.getAuthor())
                .price(book.getPrice())
                .status(book.getStatus())
                .build();
    }
}
