package com.acme.library.mapper;

import com.acme.library.domain.Book;
import com.acme.library.dto.BookDto;

public class BookMapper {
  public static BookDto toDto(Book b){
    return new BookDto(b.getId(), b.getTitle(), b.getAuthor(), b.getIsbn(), b.getPublishedDate(), b.getCopiesAvailable(), b.getVersion());
  }
  public static void updateEntity(Book b, BookDto d){
    b.setTitle(d.title());
    b.setAuthor(d.author());
    b.setIsbn(d.isbn());
    b.setPublishedDate(d.publishedDate());
    b.setCopiesAvailable(d.copiesAvailable());
  }
}
