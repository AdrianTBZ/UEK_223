package ch.zli.m223.model;

import jakarta.persistence.*;

import lombok.Data;
import org.eclipse.microprofile.openapi.annotations.media.Schema;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Entity
public class Entry {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Schema(readOnly = true)
  private Long id;

  @Column(nullable = false)
  private LocalDateTime checkIn;

  @Column(nullable = false)
  private LocalDateTime checkOut;

  @JsonIgnoreProperties({"entries"})
  @ManyToOne
  private Category category;

  @JsonIgnoreProperties({"entries"})
  @ManyToMany
  private List<Tag> tags = List.of();
}