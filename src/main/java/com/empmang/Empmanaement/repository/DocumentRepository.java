package com.empmang.Empmanaement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.empmang.Empmanaement.Entity.Document;

public interface DocumentRepository extends JpaRepository<Document, Long> { }
