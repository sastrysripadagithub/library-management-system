package com.acme.library.domain;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name="loans")
public class Loan {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(optional=false) @JoinColumn(name="book_id")
  private Book book;

  @ManyToOne(optional=false) @JoinColumn(name="member_id")
  private Member member;

  private LocalDate loanDate;
  private LocalDate dueDate;
  private LocalDate returnedDate;

  // getters/setters
  public Long getId(){return id;}
  public void setId(Long id){this.id=id;}
  public Book getBook(){return book;}
  public void setBook(Book b){this.book=b;}
  public Member getMember(){return member;}
  public void setMember(Member m){this.member=m;}
  public LocalDate getLoanDate(){return loanDate;}
  public void setLoanDate(LocalDate d){this.loanDate=d;}
  public LocalDate getDueDate(){return dueDate;}
  public void setDueDate(LocalDate d){this.dueDate=d;}
  public LocalDate getReturnedDate(){return returnedDate;}
  public void setReturnedDate(LocalDate d){this.returnedDate=d;}
}
