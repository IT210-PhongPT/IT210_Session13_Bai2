package com.re.session13_bai2.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "medicines")           // Ánh xạ tới bảng "medicines" (thường, số nhiều)
public class Medicine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // AUTO_INCREMENT phía DB
    @Column(name = "id")
    private Long id;

    @Column(name = "name", nullable = false, length = 255)
    private String name;             // Tên thuốc

    @Column(name = "unit", nullable = false, length = 50)
    private String unit;             // Đơn vị tính: viên, chai, ống...

    // ── Constructors
    public Medicine() {}             // Hibernate bắt buộc cần no-arg constructor

    public Medicine(String name, String unit) {
        this.name = name;
        this.unit = unit;
    }

    // ── Getters & Setters
    public Long getId()              { return id; }
    public void setId(Long id)       { this.id = id; }

    public String getName()          { return name; }
    public void setName(String name) { this.name = name; }

    public String getUnit()          { return unit; }
    public void setUnit(String unit) { this.unit = unit; }
}