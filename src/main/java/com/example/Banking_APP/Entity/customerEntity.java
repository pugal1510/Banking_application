package com.example.Banking_APP.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name="CUSTOMER_DETAILS")
@Data
public class customerEntity {

    @Id
    @Column(name="CUSTOMER_ID")
    private String customerid;

    @Column(name = "FIRST_NAME")
    private String firstName;
    @Column(name = "LAST_NAME")
    private String lastName;
    @Column(name = "EMAIL_ID")
    private String email;//unique
    @Column(name = "PHONE_NO")
    private String phoneNumber;
    @Column(name = "ADDRESS")
    private String add;
    @Column(name = "CREATED_BY")
    private String createdBy;
    @Column(name = "CREATED_ON")
    private LocalDateTime createdOn;
    @Column(name = "LAST_MODIFIED")
    private LocalDateTime LastModified;


}
