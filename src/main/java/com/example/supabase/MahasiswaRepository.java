package com.example.supabase;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MahasiswaRepository extends JpaRepository<Mahasiswa, Long> {
    // Spring Data JPA secara otomatis menyediakan fungsi save(), findAll(), dll.
}
