package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "customerReturn")
public class CustomerReturn {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long customerReturnId;

  private String returnDate;
  private int quantity;
  private String reason;

  @ManyToOne
  private Product product;

  
  public Long getCustomerReturnId() {
    return customerReturnId;
  }

  public void setCustomerReturnId(Long customerReturnId) {
    this.customerReturnId = customerReturnId;
  }

  public String getReturnDate() {
    return returnDate;
  }

  public void setReturnDate(String returnDate) {
    this.returnDate = returnDate;
  }

  public int getQuantity() {
    return quantity;
  }

  public void setQuantity(int quantity) {
    this.quantity = quantity;
  }

  public String getReason() {
    return reason;
  }

  public void setReason(String reason) {
    this.reason = reason;
  }

  public Product getProduct() {
    return product;
  }

  public void setProduct(Product product) {
    this.product = product;
  }
}

