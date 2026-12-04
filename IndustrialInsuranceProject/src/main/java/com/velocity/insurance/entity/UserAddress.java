package com.velocity.insurance.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Column;
import jakarta.persistence.Table;

@Entity
@Table(name = "user_address")
public class UserAddress {
		
		    @Id
		    private Long id;

		    @Column(name = "user_id")
		    private Long userId;

		    private String city;

		    private String state;

		    private String pincode;

		    public UserAddress() {
		    }

		    public Long getId() {
		        return id;
		    }

		    public void setId(Long id) {
		        this.id = id;
		    }

		    public Long getUserId() {
		        return userId;
		    }

		    public void setUserId(Long userId) {
		        this.userId = userId;
		    }

		    public String getCity() {
		        return city;
		    }

		    public void setCity(String city) {
		        this.city = city;
		    }

		    public String getState() {
		        return state;
		    }

		    public void setState(String state) {
		        this.state = state;
		    }

		    public String getPincode() {
		        return pincode;
		    }

		    public void setPincode(String pincode) {
		        this.pincode = pincode;
		    }

}
