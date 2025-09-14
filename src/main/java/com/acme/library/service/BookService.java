package com.acme.library.service;

import com.acme.library.domain.Book;
import com.acme.library.dto.BookDto;
import com.acme.library.mapper.BookMapper;
import com.acme.library.repository.BookRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

@Service
public class BookService {
  private final BookRepository repo;
  public BookService(BookRepository repo){this.repo=repo;}

  @PreAuthorize("hasAnyRole('USER','ADMIN')")
  public Page<BookDto> list(Pageable pageable){
    return repo.findAll(pageable).map(BookMapper::toDto);
  }

  @PreAuthorize("hasRole('ADMIN')")
  @Transactional
  public BookDto create(BookDto dto){
    Book b = new Book();
    BookMapper.updateEntity(b, dto);
    return BookMapper.toDto(repo.save(b));
  }

  @PreAuthorize("hasAnyRole('USER','ADMIN')")
  public BookDto get(Long id){
    return repo.findById(id).map(BookMapper::toDto).orElseThrow(() -> new EntityNotFoundException("Book not found"));
  }

  @PreAuthorize("hasRole('ADMIN')")
  @Transactional
  public BookDto update(Long id, BookDto dto, Long ifMatch){
    Book b = repo.findById(id).orElseThrow(() -> new EntityNotFoundException("Book not found"));
    if (ifMatch != null && !ifMatch.equals(b.getVersion())) {
      throw new IllegalStateException("ETag mismatch");
    }
    BookMapper.updateEntity(b, dto);
    return BookMapper.toDto(b);
  }

  @PreAuthorize("hasRole('ADMIN')")
  public void delete(Long id){
    repo.deleteById(id);
  }
}
