package com.nutech.renaldyhidayatt.simsppob.models.transaction;

import java.util.Date;

import com.nutech.renaldyhidayatt.simsppob.models.BaseModel;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "transactions")
public class Transaction extends BaseModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "transaction_id")
    private Long transactionId;

    @Column(name = "invoice_number")
    private String invoiceNumber;

    @Column(name = "description")
    private String description;

    @Column(name = "service_code")
    private String serviceCode;

    @Column(name = "service_name")
    private String serviceName;

    @Column(name = "transaction_type")
    private String transactionType;

    @Column(name = "total_amount")
    private Integer totalAmount;

    @Column(name = "createdOn")
    private Date createdOn;

    @Column(name = "service_id", nullable = true)
    private Long service;

    @Column(name = "user_id")
    private Long user;
}
