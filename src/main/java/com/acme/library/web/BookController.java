package com.acme.library.web;

import com.acme.library.dto.BookDto;
import com.acme.library.service.BookService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/books")
@Tag(name="Books")
public class BookController {

  private final BookService svc;
  public BookController(BookService s){this.svc=s;}

  @GetMapping
  @Operation(summary="List books with pagination")
  public Page<BookDto> list(Pageable pageable){
    return svc.list(pageable);
  }

  @GetMapping("/{id}")
  public ResponseEntity<BookDto> get(@PathVariable Long id){
    BookDto dto = svc.get(id);
    return ResponseEntity.ok()
      .eTag(dto.version() == null ? null : dto.version().toString())
      .body(dto);
  }

  @PostMapping
  public ResponseEntity<BookDto> create(@Valid @RequestBody BookDto dto){
    BookDto created = svc.create(dto);
    return ResponseEntity.ok(created);
  }

  @PutMapping("/{id}")
  public ResponseEntity<BookDto> update(@PathVariable Long id, @Valid @RequestBody BookDto dto,
                                        @RequestHeader(value = "If-Match", required = false) String ifMatch){
    Long v = (ifMatch == null ? null : Long.valueOf(ifMatch.replaceAll("\"", "")));
    BookDto out = svc.update(id, dto, v);
    return ResponseEntity.ok(out);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable Long id){
    svc.delete(id);
    return ResponseEntity.noContent().build();
  }
}
