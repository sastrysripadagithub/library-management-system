package com.acme.library;

import com.acme.library.dto.BookDto;
import com.acme.library.repository.BookRepository;
import com.acme.library.service.BookService;
import org.junit.jupiter.api.Test;
import org.springframework.data.domain.PageRequest;
import static org.mockito.Mockito.*;
import org.springframework.data.domain.PageImpl;
import java.util.List;

public class BookServiceTest {
  @Test
  void listBooks() {
    var repo = mock(BookRepository.class);
    when(repo.findAll(any(PageRequest.class))).thenReturn(new PageImpl<>(List.of()));
    var svc = new BookService(repo);
    svc.list(PageRequest.of(0,10));
    verify(repo, times(1)).findAll(any(PageRequest.class));
  }
}
