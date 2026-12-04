package com.velocity.insurance.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;




@Entity
@Table(name = "user_kyc")

public class Kyc    {
@Id
@Column(name ="user_id")
private Integer userId;

@Column(name ="status")
private String status;
public Integer getUserId() {
    return userId;
}

public void setUserId(Integer userId) {
    this.userId = userId;
}

public String getStatus() {
    return status;
}

public void setStatus(String status) {
    this.status = status;
}
}
