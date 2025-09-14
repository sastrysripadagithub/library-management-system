package com.acme.library.domain;

import jakarta.persistence.*;

@Entity
@Table(name="members")
public class Member {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  @Column(nullable=false, unique=true)
  private String username;
  @Column(nullable=false, unique=true)
  private String email;
  private String fullName;

  // getters/setters
  public Long getId(){return id;}
  public void setId(Long id){this.id=id;}
  public String getUsername(){return username;}
  public void setUsername(String u){this.username=u;}
  public String getEmail(){return email;}
  public void setEmail(String e){this.email=e;}
  public String getFullName(){return fullName;}
  public void setFullName(String f){this.fullName=f;}
}
