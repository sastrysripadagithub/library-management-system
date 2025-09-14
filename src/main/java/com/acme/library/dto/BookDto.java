package com.acme.library.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

@Schema(name="Book")
public record BookDto(
  Long id,
  @NotBlank String title,
  @NotBlank String author,
  @Pattern(regexp="^[0-9-]{10,17}$") String isbn,
  LocalDate publishedDate,
  @Min(0) Integer copiesAvailable,
  Long version
) {}
