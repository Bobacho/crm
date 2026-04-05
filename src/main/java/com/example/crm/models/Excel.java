package com.example.crm.models;

import com.example.crm.dto.ExcelDto;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
public class Excel {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;

  private String nombre;
  private String link;

  public Excel(ExcelDto excel) {
    // TODO realizar el constructor
  }

  public Excel(ExcelDto excel, Integer id) {
    // TODO realizar el constructor
  }
}
