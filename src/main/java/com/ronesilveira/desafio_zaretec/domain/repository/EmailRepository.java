package com.ronesilveira.desafio_zaretec.domain.repository;

import com.ronesilveira.desafio_zaretec.domain.entities.Email;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmailRepository extends JpaRepository<Email, Long> {
}
