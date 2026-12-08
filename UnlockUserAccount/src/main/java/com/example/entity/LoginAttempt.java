package com.example.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.FetchType;

@Entity
@Table(name = "login_attempts")
public class LoginAttempt {

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @OneToOne(fetch = FetchType.LAZY)
	    @JoinColumn(name = "user_id", nullable = false, unique = true)
	    private User user;

	    @Column(name = "attempt_count")
	    private int attemptCount;

	    @Column(name = "locked") 
	    private boolean locked;

	    public LoginAttempt() {
	    }

	    public Long getId() {
	        return id;
	    }

	    public void setId(Long id) {
	        this.id = id;
	    }

	    public User getUser() {
	        return user;
	    }

	    public void setUser(User user) {
	        this.user = user;
	    }

	    public int getAttemptCount() {
	        return attemptCount;
	    }

	    public void setAttemptCount(int attemptCount) {
	        this.attemptCount = attemptCount;
	    }

	    public boolean isLocked() {
	        return locked;
	    }

	    public void setLocked(boolean locked) {
	        this.locked = locked;
	    }
	
}
