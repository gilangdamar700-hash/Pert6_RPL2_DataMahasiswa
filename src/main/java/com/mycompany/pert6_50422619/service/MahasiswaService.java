/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.Pert6_50422619.service;

// Import yang dibutuhkan
import com.mycompany.Pert6_50422619.model.ModelMahasiswa;
import com.mycompany.Pert6_50422619.repository.MahasiswaRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author GILANG
 * 
 * 
 */
@Service
public class MahasiswaService {

    @Autowired
    private MahasiswaRepository repository;

    public void addMhs(ModelMahasiswa mhs) {
        // Method save() bisa untuk menambah data baru atau memperbarui data yang sudah ada
        repository.save(mhs);
    }

    public ModelMahasiswa getMhs(Long id) {
        // findById mengembalikan Optional, orElse(null) akan mengembalikan null jika tidak ditemukan
        return repository.findById(id).orElse(null);
    }

    public void updateMhs(ModelMahasiswa mhs) {
        // Method save() juga digunakan untuk update. Jika ID sudah ada, JPA akan melakukan update.
        repository.save(mhs);
    }

    public void deleteMhs(Long id) {
        repository.deleteById(id);
    }

    public List<ModelMahasiswa> getAllMahasiswa() {
        return repository.findAll();
    }

    public ModelMahasiswa getMhsById(int id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}