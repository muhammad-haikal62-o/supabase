package com.example.supabase;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SupabaseApplication {

	public static void main(String[] args) {
		SpringApplication.run(SupabaseApplication.class, args);
	}

    @Bean
    CommandLineRunner testConnection(MahasiswaRepository repository) {
        return args -> {
            try {
                Mahasiswa mahasiswa = new Mahasiswa();
                mahasiswa.setNama("John Doe");
                mahasiswa.setEmail("john@example.com");

                repository.save(mahasiswa);
                System.out.println("koneksi berhasil");
            } catch (Exception e) {
                System.out.println("koneksi gagal");
            }
        };
    }

}
