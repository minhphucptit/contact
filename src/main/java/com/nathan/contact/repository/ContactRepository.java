package com.nathan.contact.repository;

import com.nathan.contact.model.Contact;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ContactRepository extends JpaRepository<Contact, Long> {

    @Query("SELECT c FROM Contact c WHERE " +
           "(:name IS NULL OR :name = '' OR c.name LIKE %:name%) AND " +
           "(:nameKana IS NULL OR :nameKana = '' OR c.nameKana LIKE %:nameKana%) AND " +
           "(:category IS NULL OR :category = '' OR c.category = :category)")
    Page<Contact> searchContacts(
        @Param("name") String name,
        @Param("nameKana") String nameKana,
        @Param("category") String category,
        Pageable pageable
    );
}

