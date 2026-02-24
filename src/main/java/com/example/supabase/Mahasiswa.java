package com.example.supabase;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "mahasiswa")
@Data // Menggunakan Lombok untuk Getter/Setter
public class Mahasiswa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nama;

    private String email;
}
