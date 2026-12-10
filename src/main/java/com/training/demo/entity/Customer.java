package com.training.demo.entity;

import java.math.BigDecimal;
import java.time.Instant;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "customers", schema = "customer_schema")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Customer {
	 	@Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @Column(name = "first_name", nullable = false, length = 50)
	    private String firstName;

	    @Column(name = "last_name", nullable = false, length = 50)
	    private String lastName;

	    @Column(nullable = false, unique = true, length = 150)
	    private String email;

	    @Column(name = "phone_number",nullable = false, unique = true, length = 10)
	    private String phoneNumber;

	    @Enumerated(EnumType.STRING)
	    @Column(nullable = false, length = 20)
	    @Builder.Default
	    private CustomerStatus status = CustomerStatus.ACTIVE;

	    @Column(name = "wallet_balance",nullable = false, precision = 12, scale = 2)
	    @Builder.Default
	    private BigDecimal walletBalance = BigDecimal.ZERO;

	    @Version
	    private Long version;

	    @CreationTimestamp
	    @Column(name = "created_at", nullable = false, updatable = false)
	    private Instant createdAt;

	    @UpdateTimestamp
	    @Column(name = "updated_at", nullable = false)
	    private Instant updatedAt;

	    public boolean isActive() {
	        return status == CustomerStatus.ACTIVE;
	    }
	

}
