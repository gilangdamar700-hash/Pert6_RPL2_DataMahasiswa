/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pert6_50422619.controller;

import com.mycompany.Pert6_50422619.model.ModelMahasiswa;
import com.mycompany.Pert6_50422619.service.MahasiswaService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

/**
 *
 * @author GILANG
 */
public class MahasiswaController {

    @Autowired // Digunakan untuk inisialisasi MahasiswaService secara otomatis
    private MahasiswaService mahasiswaService;

    //Add new Mahasiswa (Spring Web: POST request)
    public String addMahasiswa(@RequestBody ModelMahasiswa mhs) {
        mahasiswaService.addMhs(mhs);
        return "Mahasiswa added successfully";
    }

    //Get Mahasiswa By ID (Spring Web: GET request with path variable)
    public ModelMahasiswa getMhsById(@PathVariable int id) {
        return mahasiswaService.getMhsById(id);
    }

    //Update Mahasiswa (Spring Web: PUT/POST request)
    public String updateMahasiswa(@RequestBody ModelMahasiswa mhs) {
        mahasiswaService.updateMhs(mhs);
        return "mahasiswa updated successfully";
    }

    //Delete Mahasiswa by ID (Spring Web: DELETE request with path variable)
    public void deleteMhs(int id) {
    mahasiswaRepository.deleteById(id);
}

    //Get all Mahasiswa (Spring Web: GET request)
    public List<ModelMahasiswa> getAllMahasiswa() {
        return mahasiswaService.getAllMahasiswa();
    }
}