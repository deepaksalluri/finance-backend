package com.app.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

@Entity
public class Record {

 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private Long id;

 @NotNull(message = "Amount is required")
 @Positive(message = "Amount must be greater than 0")
 private Double amount;

 @NotNull(message = "Type is required")
 private String type;

 @NotNull(message = "Category is required")
 private String category;

 private String date;
 private String description;



 public Long getId() { return id; }
 public void setId(Long id) { this.id = id; }

 public Double getAmount() { return amount; }
 public void setAmount(Double amount) { this.amount = amount; }

 public String getType() { return type; }
 public void setType(String type) { this.type = type; }

 public String getCategory() { return category; }
 public void setCategory(String category) { this.category = category; }

 public String getDate() { return date; }
 public void setDate(String date) { this.date = date; }

 public String getDescription() { return description; }
 public void setDescription(String description) { this.description = description; }
}