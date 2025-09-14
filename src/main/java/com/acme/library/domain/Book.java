package com.acme.library.domain;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "books")
public class Book {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @Column(nullable=false)
  private String title;
  @Column(nullable=false)
  private String author;
  @Column(unique=true, nullable=false)
  private String isbn;
  private LocalDate publishedDate;
  private Integer copiesAvailable;

  @Version
  private Long version;

  // getters and setters
  public Long getId(){return id;}
  public void setId(Long id){this.id=id;}
  public String getTitle(){return title;}
  public void setTitle(String title){this.title=title;}
  public String getAuthor(){return author;}
  public void setAuthor(String author){this.author=author;}
  public String getIsbn(){return isbn;}
  public void setIsbn(String isbn){this.isbn=isbn;}
  public LocalDate getPublishedDate(){return publishedDate;}
  public void setPublishedDate(LocalDate d){this.publishedDate=d;}
  public Integer getCopiesAvailable(){return copiesAvailable;}
  public void setCopiesAvailable(Integer c){this.copiesAvailable=c;}
  public Long getVersion(){return version;}
  public void setVersion(Long v){this.version=v;}
}
