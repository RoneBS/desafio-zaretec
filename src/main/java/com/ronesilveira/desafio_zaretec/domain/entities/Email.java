package com.ronesilveira.desafio_zaretec.domain.entities;

import com.ronesilveira.desafio_zaretec.domain.enums.EmailStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "emails")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Email {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String emailFrom;
    private String emailTo;
    private String emailSubject;
    private String body;
    private LocalDateTime createdAt;
    private EmailStatus emailStatus;
}
