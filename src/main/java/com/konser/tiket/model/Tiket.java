package com.konser.tiket.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Table(name = "tiket")
@Data
public class Tiket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nama_konser", nullable = false)
    private String namaKonser;

    @Column(nullable = false)
    private String lokasi;

    @Column(nullable = false)
    private LocalDate tanggal;

    @Column(nullable = false)
    private Double harga;

    @Column(nullable = false)
    private Integer stok;
}
